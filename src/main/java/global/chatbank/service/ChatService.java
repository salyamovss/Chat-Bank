package global.chatbank.service;

import global.chatbank.dto.request.ChatRequest;
import global.chatbank.dto.response.chat.ChatResponse;
import global.chatbank.entities.Chat;


public interface ChatService {
    ChatResponse createChat(ChatRequest chatRequest);
}
