package com.namjb.stagelog.song.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Instant;

@Getter
@RequiredArgsConstructor
public class SongDetailResponse {

    private final Long Id;
    private final String title;
    private final String artist;
    private final String versionName;
    private final String songKey;
    private final Integer bpm;
    //참고링크
    private final String referenceUrl;
    private final String createdByName;
    private final Instant createdAt;



}
