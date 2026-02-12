package com.electronics.user.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Getter @Setter
public class Address {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String line1;
    private String city;
    private String state;
    private String zipCode;
    private String country;
}
