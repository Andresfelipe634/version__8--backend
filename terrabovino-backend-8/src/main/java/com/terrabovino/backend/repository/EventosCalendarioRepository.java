package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.EventosCalendario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EventosCalendarioRepository extends JpaRepository<EventosCalendario, Long> {
}
