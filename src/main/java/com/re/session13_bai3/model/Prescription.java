package com.re.session13_bai3.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "prescriptions")
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String patientName;
    @OneToMany(mappedBy = "prescription",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<PrescriptionDetail> details = new ArrayList<>();
}
