package demo.ipss.demo.repository;

import demo.ipss.demo.entity.Lamina;
import demo.ipss.demo.entity.EstadoLamina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LaminaRepository extends JpaRepository<Lamina, Long> {
    List<Lamina> findByAlbumIdAndEstado(Long albumId, EstadoLamina estado);
    List<Lamina> findByAlbumId(Long albumId);
}

