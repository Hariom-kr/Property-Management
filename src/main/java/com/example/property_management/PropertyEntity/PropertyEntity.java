package com.example.property_management.PropertyEntity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="PROPERTY_TABLE")
@Getter
@Setter
@NoArgsConstructor
public class PropertyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name="PROPERTY_TITLE", nullable=false)
    private String title;
    @Column(name="EMAIL", nullable=false)
    public String Email;

    private String description;
    private String ownername;
    private Double price;
    private String address;
}
