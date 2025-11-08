package global.chatbank.service;

import global.chatbank.dto.response.MessageDto;
import global.chatbank.entities.Message;

import java.util.List;

public interface MessageService {
    Message sendMessage(Long senderId, Long chatId, String content);
    List<MessageDto> getMessagesByChat(Long chatId);
}
