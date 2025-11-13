package global.chatbank.api;

import global.chatbank.dto.request.ChatRequest;
import global.chatbank.dto.request.SignInRequest;
import global.chatbank.dto.response.AuthResponse;
import global.chatbank.dto.response.chat.ChatResponse;
import global.chatbank.entities.Chat;
import global.chatbank.service.ChatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/Chat")
@RequiredArgsConstructor
public class ChatApi {
    private final ChatService chatService;

    @PostMapping
    public ResponseEntity<ChatResponse> createChat(@RequestBody ChatRequest request) {
        ChatResponse chatResponse = chatService.createChat(request);
        return ResponseEntity.ok(chatResponse);
    }


}
