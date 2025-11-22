package hu.progmasters.vizsgaremek.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCreateCommand {

    @NotNull
    private Integer machineId;

    @NotNull
    private Integer recipeId;

    @NotNull
    private Integer userId;

    @NotBlank(message = "must not be blank")
    private String productLot;

    @NotBlank(message = "must not be blank")
    private String panelId;

    @NotBlank(message = "must not be blank")
    private String panelLot;

    @NotBlank(message = "must not be blank")
    private String coverLot;

    @NotBlank(message = "must not be blank")
    private String cableLot;

    @NotNull(message = "must not be null")
    @Past(message = "must be past date")
    private Timestamp productionTime;
}
