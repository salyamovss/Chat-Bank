package global.chatbank.dto.request;

import global.chatbank.enums.ChatType;
import global.chatbank.enums.Role;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatRequest {
    List<Long> participantIds;
    Role role;
    String chatName;
    ChatType chatType;
}