package com.namjb.stagelog.song.service;

import com.namjb.stagelog.band.entity.BandMember;
import com.namjb.stagelog.band.repository.BandMemberRepository;
import com.namjb.stagelog.song.dto.SongCreateRequest;
import com.namjb.stagelog.song.dto.SongDetailResponse;
import com.namjb.stagelog.song.dto.SongListItemResponse;
import com.namjb.stagelog.song.entity.Song;
import com.namjb.stagelog.song.repository.SongRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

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
        Song song = songRepository.save(new Song(membership.getBand(),
                request.getTitle(),
                membership,
                request.getArtist(),
                request.getVersionName(),
                request.getSongKey(),
                request.getBpm(),
                request.getReferenceUrl()));

    }


    //밴드 곡목록 보여주ㅅ
    @Transactional(readOnly = true)
    public List<SongListItemResponse> findSongs(Long bandId,String loginId) {

        BandMember membership = bandMemberRepository
                .findByBand_IdAndMember_LoginIdAndStatus(
                        bandId,loginId, BandMember.BandMemberStatus.ACTIVE)
                .orElseThrow(() -> new AccessDeniedException("밴드 멤버만 곡목록을 볼수있습니다"));

        return songRepository.findAllByBand_Id(bandId).stream()
                .map(song ->new SongListItemResponse(song.getId(),song.getTitle()))
                .toList();

    }

    @Transactional(readOnly = true)
    public Optional<SongDetailResponse> findSongDetail(Long bandId,Long songId,String loginId) {

        BandMember membership = bandMemberRepository
                .findByBand_IdAndMember_LoginIdAndStatus(
                        bandId,loginId, BandMember.BandMemberStatus.ACTIVE)
                .orElseThrow(() -> new AccessDeniedException("밴드 멤버만 곡정보를 볼수있습니다"));

        return songRepository.findByIdAndBand_Id(songId,bandId)
                .map(song -> new SongDetailResponse(
                        song.getId(),
                        song.getTitle(),
                        song.getArtist(),
                        song.getVersionName(),
                        song.getSongKey(),
                        song.getBpm(),
                        song.getReferenceUrl(),
                        song.getCreateBy().getMember().getName(),
                        song.getCreateAt()
                ));
    }
}
