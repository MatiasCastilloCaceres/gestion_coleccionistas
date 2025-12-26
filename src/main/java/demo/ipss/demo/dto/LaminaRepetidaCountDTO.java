package demo.ipss.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LaminaRepetidaCountDTO {
    private Long laminaId;
    private String codigo;
    private String nombre;
    private Integer cantidadRepetidas;
}
