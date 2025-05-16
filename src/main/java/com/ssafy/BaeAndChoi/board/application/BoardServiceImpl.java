package com.ssafy.BaeAndChoi.board.application;

import com.ssafy.BaeAndChoi.board.domain.Board;
import com.ssafy.BaeAndChoi.board.domain.PostType;
import com.ssafy.BaeAndChoi.board.dto.BoardRequestDTO;
import com.ssafy.BaeAndChoi.board.dto.BoardResponseDTO;
import com.ssafy.BaeAndChoi.board.dto.BoardUpdateDTO;
import com.ssafy.BaeAndChoi.board.repository.BoardRepository;
import com.ssafy.BaeAndChoi.exception.BadRequestException;
import com.ssafy.BaeAndChoi.user.domain.User;
import com.ssafy.BaeAndChoi.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {
    private final BoardRepository boardRepository;
    private final UserRepository userRepository;
    private static final DateTimeFormatter DTO_DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy.MM.dd HH:mm");

    public Board findById(Integer id){
        Board board = boardRepository.findById(id).orElse(null);

        return board;
    }

    @Override
    public Page<BoardResponseDTO> getBoards(String category, String sort, int page, int size) {
        // 1) 정렬 컬럼 및 방향 결정
        Sort.Direction direction = Sort.Direction.DESC;
        String sortBy;
        switch (sort) {
            case "oldest":
                direction = Sort.Direction.ASC;
                sortBy = "createdAt";
                break;
            case "views":
                sortBy = "views";
                break;
            case "likes":
                sortBy = "likes";
                break;
            case "comments":
                sortBy = "comments";
                break;
            default:
                sortBy = "createdAt";
        }

        // 2) Pageable 객체 생성
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        // 3) 카테고리 필터링 및 String → Enum 변환
        Page<Board> resultPage;
        if (category != null && !category.isBlank()) {
            PostType postType;
            try {
                postType = PostType.valueOf(category.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new BadRequestException("유효하지 않은 카테고리: " + category);
            }
            resultPage = boardRepository.findAllByCategory(postType, pageable);
        } else {
            resultPage = boardRepository.findAll(pageable);
        }

        // 4) DTO로 변환 후 반환
        return resultPage.map(BoardResponseDTO::fromEntity);
    }


    @Override
    @Transactional
    public BoardResponseDTO createBoard(String userId, BoardRequestDTO dto) {
        User writer = userRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("사용자 정보 없음"));

        // 2) 엔티티 빌드
        Board board = Board.builder()
                .title(dto.getTitle())
                .content(dto.getContent())
                .category(dto.getCategory())
                .writer(writer)
                .views(0)
                .likes(0)
                .build();

        // 3) 저장 및 DTO 변환
        Board saved = boardRepository.save(board);
        return toDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public BoardResponseDTO getBoardById(Integer id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("게시글 없음"));
        return toDTO(board);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BoardResponseDTO> getAllBoards() {
        List<Board> boards = boardRepository.findAll();
        List<BoardResponseDTO> dtos = new ArrayList<>();
        for(Board board : boards) {
            dtos.add(toDTO(board));
        }
        return dtos;
    }

    @Override
    @Transactional
    public BoardResponseDTO updateBoard(Integer id, BoardUpdateDTO dto) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("게시글 없음"));
        board.setTitle(dto.getTitle());
        board.setContent(dto.getContent());
        return toDTO(board);
    }

    @Override
    @Transactional
    public void deleteBoard(Integer id) {
        boardRepository.deleteById(id);
    }

    private BoardResponseDTO toDTO(Board board) {
        String formattedDate = board.getCreatedAt() != null
                ? board.getCreatedAt().format(DTO_DATE_FORMATTER)
                : null;

        return BoardResponseDTO.builder()
                .id(board.getId())
                .title(board.getTitle())
                .writerName(board.getWriter().getName())
                .category(board.getCategory())
                .createdAt(formattedDate)
                .views(board.getViews())
                .likes(board.getLikes())
                .build();
    }
}
