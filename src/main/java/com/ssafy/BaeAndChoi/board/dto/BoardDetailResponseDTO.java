package com.ssafy.BaeAndChoi.board.dto;

import com.ssafy.BaeAndChoi.board.domain.Board;
import com.ssafy.BaeAndChoi.board.domain.PostType;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class BoardDetailResponseDTO {
    private Integer id;
    private String title;
    private String content;
    private String writerName;
    private PostType category;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer views;
    private Integer likes;
    private List<CommentResponseDTO> comments;

    public static BoardDetailResponseDTO fromEntity(Board entity) {
        List<CommentResponseDTO> commentDTOs = entity.getComments().stream()
                .map(CommentResponseDTO::fromEntity)
                .collect(Collectors.toList());

        return BoardDetailResponseDTO.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .content(entity.getContent())
                .writerName(entity.getWriter().getName()) // User#getName() 등 실제 메서드명에 맞춰 수정
                .category(entity.getCategory())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .views(entity.getViews())
                .likes(entity.getLikes())
                .comments(commentDTOs)
                .build();
    }
}
