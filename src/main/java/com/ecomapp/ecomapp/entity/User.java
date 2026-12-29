package com.ecomapp.ecomapp.entity;

import com.ecomapp.ecomapp.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "user_table")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NonNull
    @Column(unique = true)
    private String userName;
    private String lastName;
    @NonNull
    private String password;
    @Enumerated(EnumType.STRING)
    private Role roles;
}
