package demo.ipss.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "laminas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Lamina extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El código o número de lámina no puede estar vacío")
    @Column(nullable = false)
    private String codigo;

    private String nombre;

    private String imagen;

    @NotNull(message = "El estado es requerido")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoLamina estado;

    @Min(value = 0, message = "La cantidad de repetidas no puede ser negativa")
    @Column(nullable = false)
    private Integer cantidadRepetidas = 0;

    @ManyToOne
    @JoinColumn(name = "album_id", nullable = false)
    @JsonManagedReference
    private Album album;

    @PrePersist
    protected void onCreate() {
        if (cantidadRepetidas == null) {
            cantidadRepetidas = 0;
        }
    }
}
