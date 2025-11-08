package global.chatbank.api;

import global.chatbank.dto.response.MessageDto;
import global.chatbank.entities.Message;
import global.chatbank.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageApi {
    private final MessageService messageService;
    @PostMapping("/send")
    public Message sendmessage(
            @RequestParam Long senderId,
            @RequestParam Long chatId,
            @RequestParam String content
    ){
        return messageService.sendMessage(senderId, chatId, content);
    }

    @GetMapping("/chat/{chatId}")
    public List<MessageDto> getMessagesByChat(@PathVariable Long chatId) {
        return messageService.getMessagesByChat(chatId);
    }

}
