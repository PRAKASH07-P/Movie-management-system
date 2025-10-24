package com.tekpyramid.MovieMock.Service;

import com.tekpyramid.MovieMock.Entity.Actor;
import com.tekpyramid.MovieMock.Entity.Movie;
import com.tekpyramid.MovieMock.Repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActorServiceImpl {
    private final MovieRepository movieRepository;

    public List<Actor> getActorsByMovieName(String movieName) {
        Movie movie = movieRepository.findByTitle(movieName).get();

        return movie.getActors();
    }
}
