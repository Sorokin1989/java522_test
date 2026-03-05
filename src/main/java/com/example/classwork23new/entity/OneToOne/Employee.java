package com.example.classwork23new.entity.OneToOne;

import jakarta.persistence.*;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @OneToOne
    @JoinColumn(name="workstation_id",referencedColumnName = "id",unique = true )
    private Workstation workstation;
}
