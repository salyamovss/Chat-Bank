package global.chatbank.service.impl;

import global.chatbank.dto.request.ChatRequest;
import global.chatbank.dto.response.chat.ChatResponse;
import global.chatbank.dto.response.chat.ChatUsersResponse;
import global.chatbank.dto.response.message.MessageDto;
import global.chatbank.entities.Chat;
import global.chatbank.entities.User;
import global.chatbank.exceptions.NotFoundException;
import global.chatbank.repository.ChatRepo;
import global.chatbank.repository.UserRepo;
import global.chatbank.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final ChatRepo chatRepo;
    private final UserRepo userRepo;

    @Override
    public ChatResponse createChat(ChatRequest request) {
        String usernameOrEmail = SecurityContextHolder.getContext().getAuthentication().getName();

        User creator = userRepo.findByEmail(usernameOrEmail)
                .orElseThrow(() -> new NotFoundException("Пользователь с email " + usernameOrEmail + " не найден"));

        Set<User> participants = new HashSet<>(userRepo.findAllById(request.getParticipantIds()));
        participants.add(creator);

        Chat chat = Chat.builder()
                .name(request.getChatName())
                .type(request.getChatType())
                .createdBy(creator)
                .participants(participants)
                .build();

        Chat savedChat = chatRepo.save(chat);

        List<ChatUsersResponse> participantResponses = savedChat.getParticipants().stream()
                .map(u -> new ChatUsersResponse(u.getId(), u.getName(), u.getPhoneNumber(), u.getRole()))
                .toList();

        ChatUsersResponse creatorResponse =
                new ChatUsersResponse(creator.getId(), creator.getName(), creator.getPhoneNumber(), creator.getRole());

        return new ChatResponse(
                savedChat.getId(),
                savedChat.getName(),
                participantResponses,
                creatorResponse // 👈 вот тут теперь возвращаем отдельно админа
        );
    }

}
