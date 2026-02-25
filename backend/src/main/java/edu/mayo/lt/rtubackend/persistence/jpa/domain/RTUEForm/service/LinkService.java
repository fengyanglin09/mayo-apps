package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.LinkDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.LinkRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class LinkService {

    private final LinkRepository linkRepository;

    public LinkDto getLinkByIdAndType(Long id, String type) {
        return linkRepository.findByIdAndType(id, type)
                .map(LinkDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Link not found with id: " + id + " and type: " + type));
    }

}
