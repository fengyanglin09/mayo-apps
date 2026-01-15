package edu.mayo.lt.rtubackend.persistence.jpa.domain.application.userAccess.repository;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.userAccess.model.UserAccess;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAccessRepository extends JpaRepository<UserAccess, Long> {

}
