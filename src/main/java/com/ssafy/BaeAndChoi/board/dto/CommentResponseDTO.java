package com.ssafy.BaeAndChoi.board.dto;

import com.ssafy.BaeAndChoi.board.domain.Comment;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CommentResponseDTO {
    private Integer id;
    private String content;
    private String writerName;
    private LocalDateTime createdAt;

    public static CommentResponseDTO fromEntity(Comment entity) {
        return CommentResponseDTO.builder()
            .id(entity.getId())
            .content(entity.getContent())
            .writerName(entity.getWriter().getName()) // User#getName() 등 실제 메서드명에 맞춰 수정
            .createdAt(entity.getCreatedAt())
            .build();
    }
}
