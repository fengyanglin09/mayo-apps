package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.ProductUseDef;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link ProductUseDef}
 */
@Value
public class ProductUseDefDto implements Serializable {
    Long id;
    @Size(max = 30)
    String updtUser;
    Instant updtTime;
    Boolean active;
    @Size(max = 100)
    String productUse;

    public static ProductUseDefDto fromEntity(ProductUseDef entity) {
        if (entity == null) return null;
        return new ProductUseDefDto(
            entity.getId(),
            entity.getUpdtUser(),
            entity.getUpdtTime(),
            entity.getActive(),
            entity.getProductUse()
        );
    }

    public static ProductUseDef toEntity(ProductUseDefDto dto) {
        if (dto == null) return null;
        ProductUseDef entity = new ProductUseDef();
        entity.setId(dto.getId());
        entity.setUpdtUser(dto.getUpdtUser());
        entity.setUpdtTime(dto.getUpdtTime());
        entity.setActive(dto.getActive());
        entity.setProductUse(dto.getProductUse());
        return entity;
    }
}
