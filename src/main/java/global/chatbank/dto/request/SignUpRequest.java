package global.chatbank.dto.request;

import global.chatbank.validations.PasswordValid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SignUpRequest {
    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^\\+996\\d{9}$",
            message = "Phone number must start with +996 and contain 9 digits after it"
    )
    String phoneNumber;
    @NotBlank(message = "Name cannot be empty")
    String name;
    String bio;
    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Некорректный email")
    String email;
    @PasswordValid
    String password;

}
