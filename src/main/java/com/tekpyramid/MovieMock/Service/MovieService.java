package com.tekpyramid.MovieMock.Service;

import com.tekpyramid.MovieMock.Entity.Movie;

import java.util.List;

public interface MovieService {
    String save(Movie movieRequest);

    String update(Movie movie,int id);


    List<Movie> getAllMovies();

    String deleteMovieById(int movieId);

    List<Movie> searchMoviesByTitle(String title);
}
