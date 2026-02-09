package edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.repository;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByLanId(String lanId);

    Optional<UserEntity> findByEmailAddress(String emailAddress);

    @Query(value = "select suser_name(), db_name(), @@servername, @@version", nativeQuery = true)
    Object[][] getDBInfo();

}
