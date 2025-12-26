package demo.ipss.demo.service;

import demo.ipss.demo.entity.Album;
import demo.ipss.demo.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AlbumService {

    @Autowired
    private AlbumRepository albumRepository;

    public Album create(Album album) {
        return albumRepository.save(album);
    }

    public List<Album> findAll() {
        return albumRepository.findAll();
    }

    public Optional<Album> findById(Long id) {
        return albumRepository.findById(id);
    }

    public Album update(Long id, Album albumDetails) {
        return albumRepository.findById(id).map(album -> {
            album.setNombre(albumDetails.getNombre());
            album.setFechaLanzamiento(albumDetails.getFechaLanzamiento());
            album.setTipo(albumDetails.getTipo());
            return albumRepository.save(album);
        }).orElseThrow(() -> new RuntimeException("Álbum no encontrado con ID: " + id));
    }

    public void delete(Long id) {
        albumRepository.deleteById(id);
    }
}
