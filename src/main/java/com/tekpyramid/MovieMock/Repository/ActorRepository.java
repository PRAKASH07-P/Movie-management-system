package com.tekpyramid.MovieMock.Repository;

import com.tekpyramid.MovieMock.Entity.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ActorRepository extends JpaRepository<Actor,Integer> {
    int countMoviesByActorId(Integer actorId);

    Optional<Actor> findByName(String name);
}
