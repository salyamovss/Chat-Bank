package global.chatbank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {
        org.springframework.ai.model.openai.autoconfigure.OpenAiAudioSpeechAutoConfiguration.class
})
public class ChatBankApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChatBankApplication.class, args);
    }

}
