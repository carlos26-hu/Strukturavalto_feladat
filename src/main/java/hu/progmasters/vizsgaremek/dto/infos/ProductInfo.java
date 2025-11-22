package hu.progmasters.vizsgaremek.dto.infos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductInfo {

    private Integer id;

    private String machineNumber;

    private RecipeInfo recipe;

    private Integer userId;

    private String productLot;

    private String panelId;

    private String panelLot;

    private String coverLot;

    private String cableLot;

    private Timestamp productionTime;

    private boolean deleted;
}
