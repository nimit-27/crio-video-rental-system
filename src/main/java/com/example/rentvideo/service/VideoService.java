package com.example.rentvideo.service;

import com.example.rentvideo.domain.Video;
import com.example.rentvideo.dto.VideoRequest;
import com.example.rentvideo.repo.VideoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoService {
    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    public List<Video> listAll() { return videoRepository.findAll(); }
    public List<Video> listAvailable() { return videoRepository.findByAvailableTrue(); }

    public Video create(VideoRequest req) {
        Video v = Video.builder()
                .title(req.getTitle()).director(req.getDirector()).genre(req.getGenre())
                .available(req.getAvailable()==null?true:req.getAvailable()).build();
        return videoRepository.save(v);
    }

    public Video update(Long id, VideoRequest req) {
        Video v = videoRepository.findById(id).orElseThrow(() -> new RuntimeException("Video not found"));
        v.setTitle(req.getTitle());
        v.setDirector(req.getDirector());
        v.setGenre(req.getGenre());
        if (req.getAvailable()!=null) v.setAvailable(req.getAvailable());
        return videoRepository.save(v);
    }

    public void delete(Long id) {
        if (!videoRepository.existsById(id)) throw new RuntimeException("Video not found");
        videoRepository.deleteById(id);
    }

    public Video get(Long id) {
        return videoRepository.findById(id).orElseThrow(() -> new RuntimeException("Video not found"));
    }
}
