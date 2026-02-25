package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.SiteDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.SiteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class SiteService {

    private final SiteRepository siteRepository;

    public List<SiteDto> getAllSites() {
        return siteRepository.findAll().stream()
                .map(SiteDto::fromEntity)
                .toList();
    }

}
