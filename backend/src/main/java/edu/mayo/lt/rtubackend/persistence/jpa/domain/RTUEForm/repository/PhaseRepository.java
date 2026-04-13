package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Phase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PhaseRepository extends JpaRepository<Phase, Long> {

//    List<Phase> findByStatus_Id(Long id, Pageable pageable);
//
//    List<Phase> findByStatus_IdOrderByUpdtTimeDesc(Long id, Pageable pageable);
//
//
//    //this is to find current latest set phase
//    Optional<Phase> findFirstByStatus_IdOrderByStatus_UpdtTimeDesc(Long id);
//
//    Page<Phase> findByStatus_Form_TrackingNumberIgnoreCase(String trackingNumber, Pageable pageable)    ;
////    List<Phase> findByStatus_Form_TrackingNumberIgnoreCase(String trackingNumber, Pageable pageable);

long countByStatus_Form_TrackingNumberIgnoreCase(String trackingNumber);
}
