package com.tekpyramid.MovieMock.Controller;


import com.tekpyramid.MovieMock.Entity.Actor;
import com.tekpyramid.MovieMock.Service.ActorServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/app/actor")
@RequiredArgsConstructor
public class ActorController {

    private final ActorServiceImpl actorService;

    @GetMapping("/fetch/{movie-name}")
    public ResponseEntity<List<Actor>> getActorsByMovieName(@PathVariable("movie-name") String movieName) {
        List<Actor> actors = actorService.getActorsByMovieName(movieName);
        return ResponseEntity.ok(actors);
    }


}

