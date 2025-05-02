package com.ssafy.BaeAndChoi.board.presentation;

import com.ssafy.BaeAndChoi.board.application.BoardService;
import com.ssafy.BaeAndChoi.board.dto.BoardInputDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {
    private final BoardService boardService;

    @PostMapping
    public ResponseEntity<String> addBoard(@RequestBody BoardInputDTO board) {
        return ResponseEntity.status(HttpStatus.CREATED).body(boardService.createBoard(board));
    }

    @GetMapping("deleteBoardId")
    public ResponseEntity<String> deleteBoard(@RequestParam int id) {
        return ResponseEntity.ok(boardService.deleteBoardById(id));
    }
}
