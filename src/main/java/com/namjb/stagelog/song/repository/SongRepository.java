package com.namjb.stagelog.song.repository;

import com.namjb.stagelog.song.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SongRepository extends JpaRepository<Song,Long> {

    //밴드아이디로 그 밴드에 속한 노래 가져오기
    List<Song> findAllByBand_Id(Long bandId);

    //곡id와 밴드id일치하는 곡 상세정보
    Optional<Song> findByIdAndBand_Id(Long songId,Long bandId);
}
