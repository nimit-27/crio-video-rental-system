package com.example.rentvideo.repo;

import com.example.rentvideo.domain.AppUser;
import com.example.rentvideo.domain.Rental;
import com.example.rentvideo.domain.Video;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    long countByUserIdAndReturnedAtIsNull(Long userId);
    Optional<Rental> findByUserIdAndVideoIdAndReturnedAtIsNull(Long userId, Long videoId);
    List<Rental> findByUserIdAndReturnedAtIsNull(Long userId);
}
