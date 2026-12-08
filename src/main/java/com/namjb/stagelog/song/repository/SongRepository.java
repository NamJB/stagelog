package com.namjb.stagelog.song.repository;

import com.namjb.stagelog.song.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SongRepository extends JpaRepository<Song,Long> {

    //밴드아이디로 그 밴드에 속한 노래 가져오기
    List<Song> findAllByBand_Id(Long bandId);
}
