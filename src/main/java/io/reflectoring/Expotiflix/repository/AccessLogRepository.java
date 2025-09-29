package io.reflectoring.Expotiflix.repository;


import io.reflectoring.Expotiflix.model.LogDeAcceso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccessLogRepository extends JpaRepository<LogDeAcceso, Long> {
}