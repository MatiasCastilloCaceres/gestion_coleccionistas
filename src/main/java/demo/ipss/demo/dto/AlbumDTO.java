package demo.ipss.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlbumDTO {
    private Long id;

    @NotBlank(message = "El nombre del álbum no puede estar vacío")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @PastOrPresent(message = "La fecha de lanzamiento no puede ser futura")
    private LocalDateTime fechaLanzamiento;

    @Size(max = 50, message = "El tipo debe tener máximo 50 caracteres")
    private String tipo;
}
