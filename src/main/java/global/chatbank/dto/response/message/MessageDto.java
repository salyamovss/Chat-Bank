package global.chatbank.dto.response.message;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class MessageDto {
    private Long id;
    private String content;
    private Long senderId;
    private String senderName;
    private LocalDateTime timestamp;
}
