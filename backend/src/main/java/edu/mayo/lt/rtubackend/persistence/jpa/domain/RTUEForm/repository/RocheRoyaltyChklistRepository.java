package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RocheRoyaltyChklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RocheRoyaltyChklistRepository extends JpaRepository<RocheRoyaltyChklist, Long> {
	List<RocheRoyaltyChklist> findByRequestId(@Param("requestId") Long requestId);
}
