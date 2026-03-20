package com.cg.web;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cg.entity.Track;
import com.cg.repo.TrackRepo;


@RestController
@RequestMapping("/track")
public class TrackController {

    @Autowired
    private TrackRepo trackRepo;

    
    
    @PostMapping("/addtrack")
    public ResponseEntity<String> addTrack(@RequestBody Track track) {
      
        Track savedTrack = trackRepo.save(track); 
        return new ResponseEntity<>("Track added with ID: " + savedTrack.getId(), HttpStatus.CREATED);
    }
   

 
    @GetMapping("/viewall")
    public ResponseEntity<List<Track>> getTracks() {
        List<Track> tracks = trackRepo.findAll();
        return new ResponseEntity<>(tracks, HttpStatus.OK);
    }

    
    @GetMapping("/viewbytitle")
    public ResponseEntity<List<Track>> getTracksByTitle(@RequestParam("title") String title) {
        List<Track> tracks = trackRepo.findByTitle(title);
        return new ResponseEntity<>(tracks, HttpStatus.OK);
    }

    
    @GetMapping("/viewbyid/{id}")
    public ResponseEntity<Object> getTrack(@PathVariable("id") int id) {
        Optional<Track> optTrack = trackRepo.findById(id);
        if (optTrack.isPresent()) {
            return new ResponseEntity<>(optTrack.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Track not found for ID: " + id, HttpStatus.NOT_FOUND);
        }
    }
}