package com.ecomapp.ecomapp.entity;

import com.ecomapp.ecomapp.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@Entity(name = "user_table")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 50, unique = true)
    private String userName;
    @Column(nullable = false)
    private String firstName;
    private String lastName;
    @Column(nullable = false)
    private String password;
    private String email;
    private String phone;
    @Column(nullable = false)
    private boolean isActive;
    private String profileUrl;
    @Column(nullable = false)
    private boolean accountNonLocked;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role roles;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
//    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
//    @JoinColumn(name = "address_id", referencedColumnName = "id")
//    private Address address;
}
