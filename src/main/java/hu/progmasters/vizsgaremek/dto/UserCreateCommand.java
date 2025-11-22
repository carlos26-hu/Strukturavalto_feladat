package hu.progmasters.vizsgaremek.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateCommand {

    @NotBlank(message = "must not be blank")
    @Schema(defaultValue = "John")
    private String name;

    @NotBlank(message = "must not be blank")
    @Schema(defaultValue = "123456")
    private String taxNumber;

    @NotBlank(message = "must not be blank")
    @Schema(defaultValue = "Budapest")
    private String placeOfBirth;

    @NotNull(message = "must not be null")
    @Past(message = "must be past date")
    private LocalDate dateOfBirth;
}
