package com.ucansave.api_ucansave.repository;

import com.ucansave.api_ucansave.model.Apadrinamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApadrinamientoRepository extends JpaRepository<Apadrinamiento, Long> {

    List<Apadrinamiento> findByUsuarioIdUsuarioOrderByFechaApadrinamientoDesc(Long idUsuario);
}
