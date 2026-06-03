package com.springdata.hospitalManagement.entity;

import com.springdata.hospitalManagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.engine.internal.Cascade;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_patient_email", columnNames = {"email"})
        },
        indexes = {
                @Index(name = "idx_patientGender", columnList = "gender")
        }
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ToString.Exclude
    @Column(name = "DOB", nullable = false)
    private LocalDate birthDate;

    private String email;
    private String gender;

    @CreationTimestamp
    private LocalDateTime createdDt;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", email='" + email + '\'' +
                ", gender='" + gender + '\'' +
                ", createdDt=" + createdDt +
                ", bloodGroup=" + bloodGroup +
                '}';
    }

    @OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    @JoinColumn(name = "primary_insurance_id") //Owning side
    private Insurance insurance;

    @ToString.Exclude
    @OneToMany(mappedBy = "patient", cascade = {CascadeType.REMOVE}, orphanRemoval = true)
    private List<Appointment> appointment = new ArrayList<>(); //Inverse Side
}
