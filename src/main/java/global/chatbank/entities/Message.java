package global.chatbank.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import global.chatbank.enums.MessageType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    String content; // текст сообщения

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sender_id", nullable = false)
    @JsonBackReference
    User sender; // кто отправил сообщение

    @Column(nullable = false)
    LocalDateTime timestamp = LocalDateTime.now(); // время отправки

    boolean read = false; // прочитано или нет

    @Enumerated(EnumType.STRING)
    MessageType type = MessageType.TEXT; // тип сообщения (текст, изображение и т.д.)

    String attachmentUrl; // если есть прикрепленный файл или фото

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chat_id")
    Chat chat; // связь с чатом или комнатой, если групповая переписка
}
