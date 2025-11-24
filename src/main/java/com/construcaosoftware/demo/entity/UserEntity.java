package com.construcaosoftware.demo.entity;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @NonNull
    private String firstName;
    private String lastName;
    @NonNull
    private String email;
    private String birthday;
    @NonNull
    private String password;
    @NonNull
    private String role;
}