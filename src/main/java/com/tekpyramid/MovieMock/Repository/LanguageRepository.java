package com.tekpyramid.MovieMock.Repository;

import com.tekpyramid.MovieMock.Entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LanguageRepository extends JpaRepository<Language,Integer> {
    Optional<Language> findByName(String name);
}
