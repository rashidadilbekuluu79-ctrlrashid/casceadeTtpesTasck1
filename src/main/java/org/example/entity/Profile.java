package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.example.enums.Gender;

import java.time.LocalDate;

@Entity
@Table(name = "profiles")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "profile_gen")
    @SequenceGenerator(name = "profile_gen",sequenceName = "profile_seq",allocationSize = 1)
    Long id;
    @Column(name = "first_name")
    String fullName;
    @Column(name = "date_of_birth")
    LocalDate dateOfBirth;
    @Column
    @Enumerated(EnumType.STRING)
    Gender gender;
    @Column
    String bio;

    @OneToOne(mappedBy = "profile")
    @ToString.Exclude
    private User user;
}
