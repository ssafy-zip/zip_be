package com.ssafy.BaeAndChoi.board.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "board_image")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BoardImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "board_image_id", updatable = false, nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "board_id", nullable = false)
    private Board board;

    @Column(name = "image_url", nullable = false)
    private String imageUrl;

    @Builder
    public BoardImage(Board board, String imageUrl) {
        this.board = board;
        this.imageUrl = imageUrl;
    }
}