package com.example.authservice.domain.entity;

import com.example.authservice.domain.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.Instant;
import java.util.*;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(exclude = "password")
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotBlank
    @Email
    @Size(max = 120)
    private String email;

    @NotBlank
    @Size(min = 8)
    private String password;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "role")
    @Builder.Default
    private Set<Role> roles = new HashSet<>();

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    // --- Métodos de domínio ---
    public void changePassword(String newPassword) { this.password = newPassword; }
    public void addRole(Role role) { this.roles.add(role); }
    public Set<Role> getRoles() { return Collections.unmodifiableSet(this.roles); }
    public void updateName(String newName) {
        if(newName == null || newName.isBlank()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = newName.trim();
    }

    @PrePersist
    private void prePersist() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    private void preUpdate() { this.updatedAt = Instant.now(); }

    @Override
    public boolean equals(Object o) { return (this == o) || (o instanceof User u && Objects.equals(id, u.id)); }
    @Override
    public int hashCode() { return Objects.hash(id); }
}
