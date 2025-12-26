package demo.ipss.demo.service;

import demo.ipss.demo.entity.Lamina;
import demo.ipss.demo.entity.EstadoLamina;
import demo.ipss.demo.entity.Album;
import demo.ipss.demo.repository.LaminaRepository;
import demo.ipss.demo.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class LaminaService {

    @Autowired
    private LaminaRepository laminaRepository;

    @Autowired
    private AlbumRepository albumRepository;

    public Lamina create(Lamina lamina) {
        return laminaRepository.save(lamina);
    }

    public Lamina createWithAlbum(Lamina lamina, Long albumId) {
        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Álbum no encontrado con ID: " + albumId));
        lamina.setAlbum(album);
        return laminaRepository.save(lamina);
    }

    public List<Lamina> findAll() {
        return laminaRepository.findAll();
    }

    public Optional<Lamina> findById(Long id) {
        return laminaRepository.findById(id);
    }

    public Lamina update(Long id, Lamina laminaDetails) {
        return laminaRepository.findById(id).map(lamina -> {
            lamina.setCodigo(laminaDetails.getCodigo());
            lamina.setNombre(laminaDetails.getNombre());
            lamina.setImagen(laminaDetails.getImagen());
            lamina.setEstado(laminaDetails.getEstado());
            lamina.setCantidadRepetidas(laminaDetails.getCantidadRepetidas());
            return laminaRepository.save(lamina);
        }).orElseThrow(() -> new RuntimeException("Lámina no encontrada con ID: " + id));
    }

    public void delete(Long id) {
        laminaRepository.deleteById(id);
    }

    public List<Lamina> findLaminasByAlbumAndEstado(Long albumId, EstadoLamina estado) {
        return laminaRepository.findByAlbumIdAndEstado(albumId, estado);
    }

    public List<Lamina> findLaminasByAlbumId(Long albumId) {
        return laminaRepository.findByAlbumId(albumId);
    }

    public List<Lamina> findLaminasFaltantes(Long albumId) {
        return laminaRepository.findByAlbumIdAndEstado(albumId, EstadoLamina.FALTANTE);
    }

    public List<Lamina> findLaminasRepetidas(Long albumId) {
        return laminaRepository.findByAlbumIdAndEstado(albumId, EstadoLamina.REPETIDA);
    }

    public void createBulkLaminas(Long albumId, List<Lamina> laminas) {
        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Álbum no encontrado con ID: " + albumId));

        for (Lamina lamina : laminas) {
            lamina.setAlbum(album);
            laminaRepository.save(lamina);
        }
    }

    public Integer countLaminasRepetidas(Long albumId) {
        List<Lamina> laminasRepetidas = findLaminasRepetidas(albumId);
        return laminasRepetidas.stream()
                .mapToInt(Lamina::getCantidadRepetidas)
                .sum();
    }

    public List<Lamina> findLaminasConRepetidas(Long albumId) {
        List<Lamina> todasLaminas = findLaminasByAlbumId(albumId);
        return todasLaminas.stream()
                .filter(lamina -> lamina.getCantidadRepetidas() != null && lamina.getCantidadRepetidas() > 0)
                .toList();
    }
}
