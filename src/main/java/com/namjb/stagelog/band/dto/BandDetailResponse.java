package com.namjb.stagelog.band.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Getter
@RequiredArgsConstructor
public class BandDetailResponse {

    private final Long id;
    private final String name; //밴드이름

    private final List<BandMemberSummaryResponse> members;
}
