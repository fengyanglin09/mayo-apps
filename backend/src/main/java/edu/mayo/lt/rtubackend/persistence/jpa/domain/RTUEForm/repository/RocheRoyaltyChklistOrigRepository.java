package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RocheRoyaltyChklistOrig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RocheRoyaltyChklistOrigRepository extends JpaRepository<RocheRoyaltyChklistOrig, Long> {
	List<RocheRoyaltyChklistOrig> findByRequestOrigId(Long requestOrigId);
}
