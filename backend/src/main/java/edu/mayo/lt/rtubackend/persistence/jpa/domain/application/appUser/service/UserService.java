package edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.service;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public Optional<UserEntity> getUserByLanId(String lanId) {
        return userRepository.findByLanId(lanId);
    }


    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

}
