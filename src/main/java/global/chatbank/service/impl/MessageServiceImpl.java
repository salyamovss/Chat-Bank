package global.chatbank.service.impl;

import global.chatbank.dto.response.message.MessageDto;
import global.chatbank.entities.Chat;
import global.chatbank.entities.Message;
import global.chatbank.entities.User;
import global.chatbank.exceptions.AccessDeniedException;
import global.chatbank.exceptions.NotFoundException;
import global.chatbank.repository.ChatRepo;
import global.chatbank.repository.MessageRepo;
import global.chatbank.repository.UserRepo;
import global.chatbank.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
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
    public MessageDto sendMessage(Long chatId, String content) {
        // Берём текущего пользователя из контекста Spring Security
        User sender = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Chat chat = chatRepo.findById(chatId)
                .orElseThrow(() -> new NotFoundException("Чат не найден"));

        // Проверяем, что пользователь участвует в чате
        if (!chat.getParticipants().contains(sender)) {
            throw new AccessDeniedException("Вы не являетесь участником этого чата");
        }

        Message message = Message.builder()
                .sender(sender)
                .chat(chat)
                .content(content)
                .timestamp(LocalDateTime.now())
                .build();

        Message savedMessage = messageRepo.save(message);

        return new MessageDto(
                savedMessage.getId(),
                savedMessage.getContent(),
                sender.getId(),
                sender.getName(),
                savedMessage.getTimestamp()
        );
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
