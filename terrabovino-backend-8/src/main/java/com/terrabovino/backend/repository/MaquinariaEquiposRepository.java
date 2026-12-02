package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.MaquinariaEquipos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaquinariaEquiposRepository extends JpaRepository<MaquinariaEquipos, Long> {
}
