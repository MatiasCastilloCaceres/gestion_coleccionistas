package demo.ipss.demo.controller;

import demo.ipss.demo.entity.Lamina;
import demo.ipss.demo.dto.LaminaDTO;
import demo.ipss.demo.service.LaminaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/albums/{albumId}/laminas")
@CrossOrigin(origins = "*")
public class AlbumLaminasController {

    @Autowired
    private LaminaService laminaService;

    @PostMapping("/bulk")
    public ResponseEntity<String> createBulkLaminas(@PathVariable Long albumId,
                                                     @Valid @RequestBody List<LaminaDTO> laminasDTOs) {
        try {
            List<Lamina> laminas = laminasDTOs.stream()
                    .map(this::convertDTOToEntity)
                    .collect(Collectors.toList());
            laminaService.createBulkLaminas(albumId, laminas);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Se crearon " + laminas.size() + " láminas correctamente en el álbum");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/faltantes")
    public ResponseEntity<List<Lamina>> getLaminasFaltantes(@PathVariable Long albumId) {
        return ResponseEntity.ok(laminaService.findLaminasFaltantes(albumId));
    }

    @GetMapping("/repetidas")
    public ResponseEntity<List<Lamina>> getLaminasRepetidas(@PathVariable Long albumId) {
        List<Lamina> repetidas = laminaService.findLaminasRepetidas(albumId);
        return ResponseEntity.ok(repetidas);
    }

    @GetMapping
    public ResponseEntity<List<Lamina>> getAllLaminasByAlbum(@PathVariable Long albumId) {
        return ResponseEntity.ok(laminaService.findLaminasByAlbumId(albumId));
    }

    private Lamina convertDTOToEntity(LaminaDTO dto) {
        Lamina lamina = new Lamina();
        lamina.setCodigo(dto.getCodigo());
        lamina.setNombre(dto.getNombre());
        lamina.setImagen(dto.getImagen());
        lamina.setEstado(dto.getEstado());
        lamina.setCantidadRepetidas(dto.getCantidadRepetidas() != null ? dto.getCantidadRepetidas() : 0);
        return lamina;
    }
}
