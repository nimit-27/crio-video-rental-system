package com.example.rentvideo.web;

import com.example.rentvideo.domain.Video;
import com.example.rentvideo.dto.VideoRequest;
import com.example.rentvideo.service.VideoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    // Public browse endpoint
    @GetMapping("/public/videos")
    public List<Video> browseAvailable() {
        return videoService.listAvailable();
    }

    // Protected: list all (any authenticated)
    @GetMapping("/videos")
    public List<Video> listAll() { return videoService.listAll(); }

    @GetMapping("/videos/{id}")
    public Video get(@PathVariable Long id) { return videoService.get(id); }

    // Admin-only CRUD
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/videos")
    public Video create(@Valid @RequestBody VideoRequest req) { return videoService.create(req); }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/admin/videos/{id}")
    public Video update(@PathVariable Long id, @Valid @RequestBody VideoRequest req) { return videoService.update(id, req); }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/admin/videos/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) { videoService.delete(id); return ResponseEntity.noContent().build(); }
}
