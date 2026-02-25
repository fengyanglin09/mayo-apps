package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.ProductUseDefDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.ProductUseDefRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductUseDefService {

    private final ProductUseDefRepository productUseDefRepository;


    public List<ProductUseDefDto> getAllProductUseDefs() {
        return productUseDefRepository.findAll().stream()
                .map(ProductUseDefDto::fromEntity)
                .toList();
    }

}
