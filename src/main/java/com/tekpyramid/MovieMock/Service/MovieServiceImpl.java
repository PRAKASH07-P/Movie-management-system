package com.tekpyramid.MovieMock.Service;

import com.tekpyramid.MovieMock.Entity.Actor;
import com.tekpyramid.MovieMock.Entity.Financial;
import com.tekpyramid.MovieMock.Entity.Language;
import com.tekpyramid.MovieMock.Entity.Movie;
import com.tekpyramid.MovieMock.Repository.ActorRepository;
import com.tekpyramid.MovieMock.Repository.FinancialRepository;
import com.tekpyramid.MovieMock.Repository.LanguageRepository;
import com.tekpyramid.MovieMock.Repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {
    private final MovieRepository movieRepository;
    private final LanguageRepository languageRepository;
    private final ActorRepository actorRepository;
    private final FinancialRepository financialRepository;

    @Override
    public String save(Movie movie) {

        Language inputLanguage = movie.getLanguage();
        Optional<Language> existingLang = languageRepository.findByName(inputLanguage.getName());
        existingLang.ifPresent(movie::setLanguage);


        Financial financial = movie.getFinancial();
        financial.setMovie(movie);


        List<Actor> inputActors = movie.getActors();
        List<Actor> finalActors = new ArrayList<>();

        for (Actor actor : inputActors) {
            Optional<Actor> existingActor = actorRepository.findByName(actor.getName());

            if (existingActor.isPresent()) {

                Actor dbActor = existingActor.get();
                List<Movie> moviesList = dbActor.getMovies();
                if (moviesList == null) {
                    moviesList = new ArrayList<>();
                }


                if (!moviesList.contains(movie)) {
                    moviesList.add(movie);
                }
                dbActor.setMovies(moviesList);
                finalActors.add(dbActor);
            } else {

                actor.setMovies(new ArrayList<>(List.of(movie)));
                finalActors.add(actor);
            }
        }

        movie.setActors(finalActors);

        int movieId = movieRepository.save(movie).getMovieId();

        return "Movie saved successfully! ID: " + movieId;
    }

    @Override
    public String update(Movie movie, int id) {
        Optional<Movie> existingMovieOpt = movieRepository.findById(id);
        if (existingMovieOpt.isEmpty()) {
            return "Movie with ID " + id + " not found!";
        }

        Movie existingMovie = existingMovieOpt.get();


        existingMovie.setTitle(movie.getTitle());
        existingMovie.setIndustry(movie.getIndustry());
        existingMovie.setReleaseYear(movie.getReleaseYear());
        existingMovie.setImdbRating(movie.getImdbRating());
        existingMovie.setStudio(movie.getStudio());


        Language inputLang = movie.getLanguage();
        if (inputLang != null) {
            Optional<Language> existingLang = languageRepository.findByName(inputLang.getName());
            if (existingLang.isPresent()) {
                existingMovie.setLanguage(existingLang.get());
            } else {
                existingMovie.setLanguage(inputLang);
            }
        }


        Financial inputFinancial = movie.getFinancial();
        if (inputFinancial != null) {
            Financial existingFinancial = existingMovie.getFinancial();

            if (existingFinancial == null) {

                inputFinancial.setMovie(existingMovie);
                existingMovie.setFinancial(inputFinancial);
            } else {

                existingFinancial.setBudget(inputFinancial.getBudget());
                existingFinancial.setRevenue(inputFinancial.getRevenue());
                existingFinancial.setUnit(inputFinancial.getUnit());
                existingFinancial.setCurrency(inputFinancial.getCurrency());
            }
        }


        List<Actor> updatedActors = new ArrayList<>();
        for (Actor inputActor : movie.getActors()) {

            Optional<Actor> existingActorOpt = actorRepository.findByName(inputActor.getName());
            Actor actorToUse;

            if (existingActorOpt.isPresent()) {
                actorToUse = existingActorOpt.get();
            } else {
                actorToUse = inputActor;
            }


            List<Movie> actorMovies = actorToUse.getMovies();
            if (actorMovies == null) {
                actorMovies = new ArrayList<>();
            }

            if (!actorMovies.contains(existingMovie)) {
                actorMovies.add(existingMovie);
            }

            actorToUse.setMovies(actorMovies);
            updatedActors.add(actorToUse);
        }

        existingMovie.setActors(updatedActors);


        movieRepository.save(existingMovie);

        return "Movie (ID: " + id + ") updated successfully!";
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public String deleteMovieById(int movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + movieId));


        Language language = movie.getLanguage();
        if (language != null) {
            movie.setLanguage(null);


            List<Movie> moviesWithLang = movieRepository.findAll()
                    .stream()
                    .filter(m -> m.getLanguage() != null && m.getLanguage().getLanguageId() == language.getLanguageId())
                    .toList();

            if (moviesWithLang.isEmpty()) {
                languageRepository.delete(language);
            }
        }


        if (movie.getActors() != null) {
            for (Actor actor : movie.getActors()) {
                List<Movie> actorMovies = actor.getMovies();
                actorMovies.remove(movie);


                if (actorMovies.isEmpty()) {
                    actorRepository.delete(actor);
                }
            }
            movie.getActors().clear();
        }


        Financial financial = movie.getFinancial();
        if (financial != null) {
            financial.setMovie(null);
            movie.setFinancial(null);
            financialRepository.delete(financial);
        }


        movieRepository.delete(movie);

        return "Movie deleted successfully with id: " + movieId;

    }



    @Override
    public List<Movie> searchMoviesByTitle(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title);
    }


}

