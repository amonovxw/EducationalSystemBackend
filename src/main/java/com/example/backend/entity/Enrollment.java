package com.example.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "enrollment")
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @OneToOne(cascade = CascadeType.ALL)
    private User userId;
    @OneToOne(cascade = CascadeType.ALL)
    private Group group;
    @Column(name = "statusPayment")
    private boolean active;
    @Column(name = "enrollmentDateInDate")
    private Date enrollmentDate;
}
