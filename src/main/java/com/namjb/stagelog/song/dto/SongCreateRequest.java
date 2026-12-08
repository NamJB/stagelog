package com.namjb.stagelog.song.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

// bpm,key등 추가예정


@Getter
@Setter
public class SongCreateRequest {

    //노래 제목
    @NotBlank(message = "곡제목을 입력해주세요")
    private String title;
}
