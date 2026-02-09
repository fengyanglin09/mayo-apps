package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.ProductUseDef;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductUseDefRepository extends JpaRepository<ProductUseDef, Long> {
    Optional<ProductUseDef> findByProductUseIgnoreCase(String productUse);

}
