package hu.progmasters.vizsgaremek.dto;

import hu.progmasters.vizsgaremek.domain.enums.StatusType;
import hu.progmasters.vizsgaremek.exceptionhandling.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MachineStatusCreateCommand {

    @NotNull
    @Status(enumClass = StatusType.class)
    private StatusType statusType;

    @NotNull
    private Integer productId;

    @NotNull
    private Timestamp startTime;

    @NotBlank
    private String description;
}
