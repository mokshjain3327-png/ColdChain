
package com.coldchain.backend.facility;

import com.coldchain.backend.organization.Organization;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Getter
@Entity
@Table(name = "facilities")
public class Facility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String address;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    // Required by JPA
    protected Facility() {
    }

    // Builder only exposes fields needed during creation
    @Builder
    public Facility(String name, String address, Organization organization) {
        this.name = name;
        this.address = address;
        this.organization = organization;
    }

    public void updateDetails(String name, String address) {
        this.name = name;
        this.address = address;
    }
}
