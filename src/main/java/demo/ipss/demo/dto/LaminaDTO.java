package demo.ipss.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import demo.ipss.demo.entity.EstadoLamina;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LaminaDTO {
    private Long id;

    @NotNull(message = "El ID del álbum es requerido")
    private Long albumId;

    @NotBlank(message = "El código o número de lámina no puede estar vacío")
    @Size(min = 1, max = 50, message = "El código debe tener entre 1 y 50 caracteres")
    private String codigo;

    @Size(max = 100, message = "El nombre debe tener máximo 100 caracteres")
    private String nombre;

    @Size(max = 255, message = "La URL de imagen debe tener máximo 255 caracteres")
    private String imagen;

    @NotNull(message = "El estado es requerido")
    private EstadoLamina estado;

    @Min(value = 0, message = "La cantidad de repetidas no puede ser negativa")
    private Integer cantidadRepetidas = 0;
}
