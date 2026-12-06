package com.namjb.stagelog.band.controller;


import com.namjb.stagelog.band.dto.*;
import com.namjb.stagelog.band.entity.BandInvite;
import com.namjb.stagelog.band.service.BandService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bands")
@RequiredArgsConstructor
public class BandController {

    private final BandService bandService;


    @PostMapping
    public ResponseEntity<BandCreateResponse> create(
            @RequestBody @Valid BandCreateRequest request,
            Authentication authentication) {

        String loginId = authentication.getName();

        BandCreateResponse response = bandService.create(loginId, request);


        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/my")
    public List<MyBandListItemResponse> findMyBands(Authentication authentication){

        String loginId = authentication.getName();

        return bandService.findMyBands(loginId);
    }

    @PostMapping("/{bandId}/invite")
    public BandInviteResponse getInvite(
            @PathVariable("bandId") long bandId,
            Authentication authentication
    ) {
        String loginId = authentication.getName();
        BandInvite invite = bandService.getInvite(bandId,loginId);

        return new BandInviteResponse(invite.getCode(),invite.getExpiresAt());

    }

    @GetMapping("/{bandId}")
    public BandDetailResponse findBandDetail(
            @PathVariable("bandId") long bandId,
            Authentication authentication
    ){
        String loginId = authentication.getName();
        return bandService.findBandDetail(bandId,loginId);
    }
    //밴드가입
    @PostMapping("/join")
    public ResponseEntity<Void> join(
            @RequestBody @Valid BandJoinRequest request,
            Authentication authentication
    ){
        bandService.join(authentication.getName(), request.getCode());
        return ResponseEntity.noContent().build();
    }


}
