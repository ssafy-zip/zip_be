package com.ssafy.BaeAndChoi.board.application;

import com.ssafy.BaeAndChoi.board.domain.Board;
import com.ssafy.BaeAndChoi.board.dto.BoardInputDTO;
import com.ssafy.BaeAndChoi.board.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardRepository boardRepository;

    public String createBoard(BoardInputDTO input) {
        Board board = Board.builder()
                .userId(input.getUserId())
                .title(input.getTitle())
                .content(input.getContent())
                .createdAt(input.getCreatedAt())
                .updatedAt(input.getUpdatedAt())
                .views(input.getViews())
                .likes(input.getLikes())
                .build();

        boardRepository.save(board);
        return "success create board";
    }
}
