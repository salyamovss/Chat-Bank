package global.chatbank.repository;

import global.chatbank.entities.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepo extends JpaRepository<Message, Long> {
    List<Message> findAllByChatIdOrderByTimestampAsc(Long chatId);
    Page<Message> findAllByChatIdOrderByTimestampAsc(Long chatId, Pageable pageable);
}
