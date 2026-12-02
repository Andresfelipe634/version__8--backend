package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Proveedores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProveedoresRepository extends JpaRepository<Proveedores, Long> {
}
