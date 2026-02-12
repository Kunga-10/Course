package com.electronics.user.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

@Entity @Table(name="users") @Getter @Setter
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String email;
    private String password;
    private String fullName;
    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Role> roles;
    @OneToMany(cascade = CascadeType.ALL)
    private Set<Address> addresses;
}
