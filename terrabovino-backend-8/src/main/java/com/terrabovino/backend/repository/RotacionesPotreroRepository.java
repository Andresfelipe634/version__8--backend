package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.RotacionesPotrero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RotacionesPotreroRepository extends JpaRepository<RotacionesPotrero, Long> {
}
