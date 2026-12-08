package com.namjb.stagelog.song.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SongCreateRequest {

    //노래 제목
    @NotBlank(message = "곡제목을 입력해주세요")
    private String title;

    //노래 BPM
    @Positive(message = "BPM은 1이상이여야 합니다")
    private Integer bpm;

    //노래 아티스트
    private String artist;

    //노래 버전
    private String versionName;

    //노래 key
    private String songKey;

    //노래 참고 링크
    private String referenceUrl;


}
