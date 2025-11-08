package global.chatbank.service.impl;

import global.chatbank.dto.response.MessageDto;
import global.chatbank.entities.Chat;
import global.chatbank.entities.Message;
import global.chatbank.entities.User;
import global.chatbank.exceptions.NotFoundException;
import global.chatbank.repository.ChatRepo;
import global.chatbank.repository.MessageRepo;
import global.chatbank.repository.UserRepo;
import global.chatbank.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MessageServiceImpl implements MessageService {
    private final MessageRepo messageRepo;
    private final UserRepo userRepo;
    private final ChatRepo chatRepo;

    @Override
    @Transactional
    public Message sendMessage(Long senderId, Long chatId, String content) {
        User sender = userRepo.findById(senderId)
                .orElseThrow(() -> new NotFoundException("Отправитель не найдено"));
        Chat chat = chatRepo.findById(chatId)
                .orElseThrow(() -> new NotFoundException("чат не найдено"));

        Message message = Message.builder()
                .sender(sender)
                .chat(chat)
                .content(content)
                .timestamp(LocalDateTime.now())
                .build();
        return messageRepo.save(message);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MessageDto> getMessagesByChat(Long chatId) {
        List<Message> messages = messageRepo.findAllByChatIdOrderByTimestampAsc(chatId);
        return messages.stream()
                .map(m -> new MessageDto(
                        m.getId(),
                        m.getContent(),
                        m.getSender().getId(),
                        m.getSender().getName(),
                        m.getTimestamp()
                ))
                .collect(Collectors.toList());
    }
}
