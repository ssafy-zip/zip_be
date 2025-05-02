package com.ssafy.BaeAndChoi.board.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class BoardInputDTO {
    private Integer id;
    private Integer userId;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer views;
    private Integer likes;
}
