package global.chatbank.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SignInRequest {

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^\\+996\\d{9}$",
            message = "Phone number must start with +996 and contain 9 digits after it"
    )
    String phoneNumber;

    @NotBlank(message = "Password cannot be empty")
    String password;
}
