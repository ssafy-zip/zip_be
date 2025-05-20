package com.ssafy.BaeAndChoi.chatbot.presentation;

import com.ssafy.BaeAndChoi.chatbot.config.Config;
import com.ssafy.BaeAndChoi.chatbot.domain.ChatMessage;
import com.ssafy.BaeAndChoi.chatbot.repository.ChatMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClient.ChatClientRequestSpec;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class AIController {

    private final ChatClient chatClient;
    private final ChatMessageRepository chatMessageRepository;

    @GetMapping("/history")
    public ResponseEntity<List<ChatMessage>> getChatHistory(@RequestParam String userId) {
        List<ChatMessage> history = chatMessageRepository.findByUserIdOrderByTimestampAsc(userId);
        return ResponseEntity.ok(history);
    }

    @PostMapping("")
    public ResponseEntity<Map<String, String>> sendMessage(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody Map<String, String> request
    ) {
        String userId = userDetails.getUsername();

        ChatClientRequestSpec prompt = chatClient.prompt()
                .system(Config.DEFAULT_PROMPT);

        String userInput = request.get("userInput");

        Flux<String> aiResponse = prompt.user(userInput)
                .stream().content();

        String content = aiResponse.collectList().block().stream().collect(Collectors.joining());

        ChatMessage userMsg = new ChatMessage(userId, "user", userInput);
        chatMessageRepository.save(userMsg);

        ChatMessage assistantMsg = new ChatMessage(userId, "assistant", content);
        chatMessageRepository.save(assistantMsg);

        // 3) 결과 반환
        Map<String, String> response = Map.of(
                "role", "assistant",
                "content", content,
                "userTimestamp", String.valueOf(userMsg.getTimestamp()),
                "assistantTimestamp", String.valueOf(assistantMsg.getTimestamp())
        );
        return ResponseEntity.ok(response);
    }
}
