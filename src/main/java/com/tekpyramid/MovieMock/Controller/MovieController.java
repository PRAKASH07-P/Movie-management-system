package com.tekpyramid.MovieMock.Controller;

import com.tekpyramid.MovieMock.Dto.MovieDto;
import com.tekpyramid.MovieMock.Entity.Actor;
import com.tekpyramid.MovieMock.Entity.Movie;
import com.tekpyramid.MovieMock.Response.SuccessResponse;
import com.tekpyramid.MovieMock.Service.MovieService;
import com.tekpyramid.MovieMock.Service.MovieServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app/movie")
public class MovieController {

    @Autowired
    private MovieServiceImpl movieService;


    @PostMapping("/save")
    public ResponseEntity<SuccessResponse> saveMovie(@RequestBody @Valid Movie movie) {
        String resultMessage = movieService.save(movie);

        SuccessResponse response = new SuccessResponse();
        response.setMessage(resultMessage);
        response.setError(false);
        response.setHttpStatus(HttpStatus.CREATED);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SuccessResponse> updateMovie(@RequestBody Movie movie,@PathVariable("id") int id) {
        String resultMessage = movieService.update(movie,id);

        SuccessResponse response = new SuccessResponse();
        response.setMessage(resultMessage);
        response.setError(false);
        response.setHttpStatus(HttpStatus.ACCEPTED);

        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }

    @GetMapping("/fetch/all")
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }


    @GetMapping("/fetch/search")
    public List<Movie> searchMovies(@RequestParam("title") String title) {
        return movieService.searchMoviesByTitle(title);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMovieById(@PathVariable int id){

        String message = movieService.deleteMovieById(id);
        SuccessResponse successResponse=new SuccessResponse();
        successResponse.setHttpStatus(HttpStatus.OK);
        successResponse.setError(false);
        successResponse.setMessage(message);
        successResponse.setData(null);
        return ResponseEntity.status(HttpStatus.OK).body(message);
    }



}

