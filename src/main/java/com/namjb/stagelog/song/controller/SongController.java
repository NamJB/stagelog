package com.namjb.stagelog.song.controller;

import com.namjb.stagelog.song.dto.SongCreateRequest;
import com.namjb.stagelog.song.dto.SongDetailResponse;
import com.namjb.stagelog.song.dto.SongListItemResponse;
import com.namjb.stagelog.song.service.SongService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bands/{bandId}/songs")
public class SongController {

    private final SongService songService;

    @PostMapping
    public ResponseEntity<Void> create(
            @PathVariable("bandId") Long bandId,
            @Valid @RequestBody SongCreateRequest request,
            Authentication authentication
    ) {
        songService.create(bandId,authentication.getName(),request);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public List<SongListItemResponse> findSongs(
            @PathVariable("bandId") Long bandId,
            Authentication authentication
    ){
        return songService.findSongs(bandId, authentication.getName());
    }

    @GetMapping("/{songId}")
    public ResponseEntity<SongDetailResponse> findSongDetail(
            @PathVariable("bandId") Long bandId,
            @PathVariable("songId") Long songId,
            Authentication authentication
    ){
      return ResponseEntity.of(songService.findSongDetail(bandId,songId,authentication.getName()));
    }
}
