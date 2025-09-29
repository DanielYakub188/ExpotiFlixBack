package io.reflectoring.Expotiflix.repository;

import io.reflectoring.Expotiflix.model.Busqueda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SearchRepository extends JpaRepository<Busqueda, Long> {
}
