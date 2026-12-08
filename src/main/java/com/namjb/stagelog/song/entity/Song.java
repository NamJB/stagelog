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

    //노래제목
    @Column(nullable = false)
    private String title;

    //원곡 아티스트
    @Column
    private String artist;

    //노래 버전 예시 : 라이브,어쿠스틱 원곡,
    @Column(name = "version_name")
    private String versionName;

    //노래 Key
    @Column
    private String songKey;

    //노래 bpm
    @Column
    private Integer bpm;

    //노래 참고 링크
    @Column(name = "reference_url",length = 2048)
    private String referenceUrl;

    //곡을 등록한 맴버
    @ManyToOne(fetch = FetchType.LAZY ,optional = false)
    @JoinColumn(name = "created_by_member_id",nullable = false)
    private BandMember createBy;

    //생성시각
    @Column(name ="create_at",nullable = false)
    private Instant createAt;

    public Song(Band band, String title,BandMember createBy,
                String artist,String versionName,String songKey,
                Integer bpm,String referenceUrl){
        this.band = band;
        this.title = title;
        this.createBy = createBy;
        this.createAt = Instant.now();

        this.artist = artist;
        this.versionName = versionName;
        this.songKey = songKey;
        this.bpm = bpm;
        this.referenceUrl = referenceUrl;
    }
}
