package dev.scottiere.demo.repository;

import dev.scottiere.demo.Model.CarroModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarroRepository extends JpaRepository<CarroModel,Long> {
}
