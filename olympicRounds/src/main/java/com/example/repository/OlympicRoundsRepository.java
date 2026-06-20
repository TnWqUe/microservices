package com.example.repository;

import com.example.entity.OlympicRounds;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OlympicRoundsRepository extends JpaRepository<OlympicRounds, Long> {
    Optional<OlympicRounds> findByMobileNumber(String mobileNumber);

    Optional<OlympicRounds> findByOlympicRoundNumber(Long olympicRoundNumber);
}
