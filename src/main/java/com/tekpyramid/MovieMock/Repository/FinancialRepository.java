package com.tekpyramid.MovieMock.Repository;

import com.tekpyramid.MovieMock.Entity.Financial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FinancialRepository extends JpaRepository<Financial,Integer> {
}
