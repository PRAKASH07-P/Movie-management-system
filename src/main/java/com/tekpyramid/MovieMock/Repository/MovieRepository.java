package com.tekpyramid.MovieMock.Repository;

import com.tekpyramid.MovieMock.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie,Integer> {
    Optional<Movie> findByTitle(String title);
    List<Movie> findByTitleContainingIgnoreCase(String keyword);
}
