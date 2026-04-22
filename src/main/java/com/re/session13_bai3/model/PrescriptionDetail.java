package com.re.session13_bai3.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "prescription_details")
public class PrescriptionDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String medicineName;
    private int quantity;
    @ManyToOne
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;

}
