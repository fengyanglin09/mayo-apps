package edu.mayo.lt.rtubackend.persistence.jpa.domain.application.userAccess.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.Instant;


@Setter
@Getter
@Accessors(fluent = true)
@Entity
@Table(name = "UserAccess")
public class UserAccess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Add an id if you want a primary key, otherwise use composite key

    @Column(name = "appUserId", nullable = false)
    private Long appUserId;

    @Column(name = "accessDateTime", nullable = false)
    private Instant accessDateTime;

}
