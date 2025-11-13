package global.chatbank.service;

import global.chatbank.dto.response.message.MessageDto;
import global.chatbank.entities.Message;

import java.util.List;

public interface MessageService {
    MessageDto sendMessage(Long chatId, String content);
    List<MessageDto> getMessagesByChat(Long chatId);
}
