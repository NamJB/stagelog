package com.namjb.stagelog.band.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BandJoinRequest {

    //코드 빠졌거나 공백들어오면 입력오류
    @NotBlank(message = "초대코드를 입력해주세요")
    private String code;
}
