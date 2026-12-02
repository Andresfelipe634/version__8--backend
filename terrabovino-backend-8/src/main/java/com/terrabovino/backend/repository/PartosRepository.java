package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Partos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PartosRepository extends JpaRepository<Partos, Long> {
}
