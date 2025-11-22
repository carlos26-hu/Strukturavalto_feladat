package hu.progmasters.vizsgaremek.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String productCode;

    private String panelCode;

    private String coverCode;

    private String cableCode;

    private String cableLength;

    private String cableLengthTolerance;

    private Boolean deleted;

    private String machineType;

    @OneToMany(mappedBy = "machine", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Product> productList;
}