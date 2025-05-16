package com.ssafy.BaeAndChoi.news.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "news")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class News {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 뉴스 제목 */
    @Column(nullable = false)
    private String title;

    /** 뉴스 상세 페이지 링크 (네이버 뉴스 URL) */
    @Column(nullable = false, unique = true, length = 500)
    private String link;

    /** 본문 요약 또는 설명 */
    @Column(columnDefinition = "TEXT")
    private String description;

    /** 뉴스 출처 (언론사명) */
    @Column(length = 100)
    private String source;

    /** 크롤링된 시각 (DB 저장 시점) */
    @Column(nullable = false)
    private LocalDateTime crawledAt;

    @PrePersist
    public void prePersist() {
        this.crawledAt = LocalDateTime.now();
    }
}
