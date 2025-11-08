package global.chatbank.entities;

import global.chatbank.enums.ChatType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "chats")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Chat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false)
    String name; // название чата (например, "Team Project", "Chat with John")

    @Enumerated(EnumType.STRING)
    ChatType type; // тип: личный или групповой

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "chat_users",
            joinColumns = @JoinColumn(name = "chat_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    Set<User> participants; // пользователи, участвующие в чате

    @OneToMany(mappedBy = "chat", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Message> messages; // список сообщений в этом чате

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    User createdBy; // кто создал чат

    LocalDateTime createdAt = LocalDateTime.now(); // время создания

    LocalDateTime updatedAt = LocalDateTime.now(); // последнее обновление (например, новое сообщение)
}
