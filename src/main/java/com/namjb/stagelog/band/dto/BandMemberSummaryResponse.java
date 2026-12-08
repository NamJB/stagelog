package com.namjb.stagelog.band.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class BandMemberSummaryResponse {

    //회원이름
    private final String name;
    //리더인지아닌지 확인
    private final boolean leader;
}
