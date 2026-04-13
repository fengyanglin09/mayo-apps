package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Phase;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.PhaseDef;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.PhaseDefRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class PhaseService {

    private final PhaseDefRepository  phaseDefRepository;

    public Phase createPhaseWithPhaseDef(Long phaseDefId, String updtUser, String phaseDesc) {
        if (phaseDefId == null) throw new IllegalArgumentException("phaseDefId is required");
        if (updtUser == null) throw new IllegalArgumentException("updtUser is required");


        PhaseDef phaseDef = phaseDefRepository.findById(phaseDefId)
                .orElseThrow(() -> new IllegalArgumentException("PhaseDef not found for id: " + phaseDefId));

        Phase phase = new Phase();
        phase.setPhaseDef(phaseDef);
        phase.setUpdtUser(updtUser);
        phase.setPhaseDesc(phaseDesc);

        return phase;
    }

}
