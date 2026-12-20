package com.franquicias.api.repository;

import com.franquicias.api.entity.Franquicia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FranquiciaRepository extends JpaRepository<Franquicia,Long> {
}
