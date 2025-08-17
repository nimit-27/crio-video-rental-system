package com.example.rentvideo.service;

import com.example.rentvideo.domain.AppUser;
import com.example.rentvideo.domain.Rental;
import com.example.rentvideo.domain.Video;
import com.example.rentvideo.repo.RentalRepository;
import com.example.rentvideo.repo.UserRepository;
import com.example.rentvideo.repo.VideoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class RentalService {
    private final RentalRepository rentalRepository;
    private final UserRepository userRepository;
    private final VideoRepository videoRepository;

    public RentalService(RentalRepository rentalRepository, UserRepository userRepository, VideoRepository videoRepository) {
        this.rentalRepository = rentalRepository;
        this.userRepository = userRepository;
        this.videoRepository = videoRepository;
    }

    @Transactional
    public Rental rent(String userEmail, Long videoId) {
        AppUser user = userRepository.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found"));
        if (rentalRepository.countByUserIdAndReturnedAtIsNull(user.getId()) >= 2) {
            throw new IllegalStateException("Active rental limit reached (max 2)");
        }
        Video video = videoRepository.findById(videoId).orElseThrow(() -> new RuntimeException("Video not found"));
        if (!video.isAvailable()) throw new IllegalStateException("Video not available");
        video.setAvailable(false);
        Rental rental = Rental.builder().user(user).video(video).rentedAt(Instant.now()).build();
        videoRepository.save(video);
        return rentalRepository.save(rental);
    }

    @Transactional
    public Rental returnVideo(String userEmail, Long videoId) {
        AppUser user = userRepository.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found"));
        Rental rental = rentalRepository.findByUserIdAndVideoIdAndReturnedAtIsNull(user.getId(), videoId)
                .orElseThrow(() -> new RuntimeException("Active rental not found"));
        rental.setReturnedAt(Instant.now());
        Video v = rental.getVideo();
        v.setAvailable(true);
        videoRepository.save(v);
        return rentalRepository.save(rental);
    }

    public List<Rental> myActiveRentals(String userEmail) {
        AppUser user = userRepository.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found"));
        return rentalRepository.findByUserIdAndReturnedAtIsNull(user.getId());
    }
}
