package com.example.rentvideo.web;

import com.example.rentvideo.domain.Rental;
import com.example.rentvideo.service.RentalService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @PostMapping("/{videoId}/rent")
    public Rental rent(@AuthenticationPrincipal User principal, @PathVariable Long videoId) {
        return rentalService.rent(principal.getUsername(), videoId);
    }

    @PostMapping("/{videoId}/return")
    public Rental returnVideo(@AuthenticationPrincipal User principal, @PathVariable Long videoId) {
        return rentalService.returnVideo(principal.getUsername(), videoId);
    }

    @GetMapping("/me/active")
    public List<Rental> myActive(@AuthenticationPrincipal User principal) {
        return rentalService.myActiveRentals(principal.getUsername());
    }
}
