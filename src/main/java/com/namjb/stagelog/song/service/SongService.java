package com.namjb.stagelog.song.service;

import com.namjb.stagelog.band.entity.BandMember;
import com.namjb.stagelog.band.repository.BandMemberRepository;
import com.namjb.stagelog.song.dto.SongCreateRequest;
import com.namjb.stagelog.song.dto.SongListItemResponse;
import com.namjb.stagelog.song.entity.Song;
import com.namjb.stagelog.song.repository.SongRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SongService {

    private final BandMemberRepository bandMemberRepository;
    private final SongRepository songRepository;

    //곡생성
    @Transactional
    public void create(Long bandId, String loginId, SongCreateRequest request){

        BandMember membership = bandMemberRepository
                .findByBand_IdAndMember_LoginIdAndStatus(
                        bandId,loginId, BandMember.BandMemberStatus.ACTIVE)
                .orElseThrow(() -> new AccessDeniedException("밴드 멤버만 곡을 등록할 수 있습니다"));

        //dto로 나중에 바꿔주기
        Song song = songRepository.save(new Song(membership.getBand(),request.getTitle(),membership));

    }


    //밴드 곡목록 보여주기
    @Transactional
    public List<SongListItemResponse> findSongs(Long bandId,String loginId) {

        BandMember membership = bandMemberRepository
                .findByBand_IdAndMember_LoginIdAndStatus(
                        bandId,loginId, BandMember.BandMemberStatus.ACTIVE)
                .orElseThrow(() -> new AccessDeniedException("밴드 멤버만 곡목록을 볼수있습니다"));

        return songRepository.findAllByBand_Id(bandId).stream()
                .map(song ->new SongListItemResponse(song.getId(),song.getTitle()))
                .toList();

    }
}
