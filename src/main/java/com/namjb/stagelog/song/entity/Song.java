package com.namjb.stagelog.song.entity;

import com.namjb.stagelog.band.entity.Band;
import com.namjb.stagelog.band.entity.BandMember;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name="song")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //밴드 아이디
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "band_id",nullable = false)
    private Band band;

    //제목
    @Column(nullable = false)
    private String title;

    //곡을 등록한 맴버
    @ManyToOne(fetch = FetchType.LAZY ,optional = false)
    @JoinColumn(name = "created_by_member_id",nullable = false)
    private BandMember createBy;

    //생성시각
    @Column(name ="create_at",nullable = false)
    private Instant createAt;

    public Song(Band band, String title,BandMember createBy){
        this.band = band;
        this.title = title;
        this.createBy = createBy;
        this.createAt = Instant.now();

    }
}
