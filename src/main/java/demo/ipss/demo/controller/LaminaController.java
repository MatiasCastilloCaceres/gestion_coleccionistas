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
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/laminas")
@CrossOrigin(origins = "*")
public class LaminaController {

    @Autowired
    private LaminaService laminaService;

    @PostMapping
    public ResponseEntity<Lamina> createLamina(@Valid @RequestBody LaminaDTO laminaDTO) {
        Lamina lamina = convertDTOToEntity(laminaDTO);
        Lamina createdLamina = laminaService.createWithAlbum(lamina, laminaDTO.getAlbumId());
        return new ResponseEntity<>(createdLamina, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Lamina>> getAllLaminas() {
        return ResponseEntity.ok(laminaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lamina> getLaminaById(@PathVariable Long id) {
        Optional<Lamina> lamina = laminaService.findById(id);
        return lamina.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Lamina> updateLamina(@PathVariable Long id, @Valid @RequestBody LaminaDTO laminaDTO) {
        try {
            Lamina lamina = convertDTOToEntity(laminaDTO);
            Lamina updatedLamina = laminaService.update(id, lamina);
            return ResponseEntity.ok(updatedLamina);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLamina(@PathVariable Long id) {
        laminaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/album/{albumId}/faltantes")
    public ResponseEntity<List<Lamina>> getLaminasFaltantes(@PathVariable Long albumId) {
        return ResponseEntity.ok(laminaService.findLaminasFaltantes(albumId));
    }

    @GetMapping("/search/album/{albumId}/repetidas")
    public ResponseEntity<List<Lamina>> getLaminasRepetidas(@PathVariable Long albumId) {
        return ResponseEntity.ok(laminaService.findLaminasRepetidas(albumId));
    }

    @GetMapping("/search/album/{albumId}/cantidad-repetidas")
    public ResponseEntity<Integer> getTotalLaminasRepetidas(@PathVariable Long albumId) {
        Integer total = laminaService.countLaminasRepetidas(albumId);
        return ResponseEntity.ok(total);
    }

    @GetMapping("/search/album/{albumId}/con-repetidas")
    public ResponseEntity<List<Lamina>> getLaminasConRepetidas(@PathVariable Long albumId) {
        return ResponseEntity.ok(laminaService.findLaminasConRepetidas(albumId));
    }

    @PostMapping("/album/{albumId}/bulk")
    public ResponseEntity<String> createBulkLaminas(@PathVariable Long albumId,
                                                     @Valid @RequestBody List<LaminaDTO> laminasDTOs) {
        try {
            List<Lamina> laminas = laminasDTOs.stream()
                    .map(this::convertDTOToEntity)
                    .collect(Collectors.toList());
            laminaService.createBulkLaminas(albumId, laminas);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Se crearon " + laminas.size() + " láminas correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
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
