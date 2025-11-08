package global.chatbank.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class MessageDto {
    private Long id;
    private String content;
    private Long senderId;
    private String senderName;
    private LocalDateTime timestamp;
    // + конструкторы/getters/setters
}
