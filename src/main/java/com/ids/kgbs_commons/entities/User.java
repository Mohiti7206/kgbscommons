package com.ids.kgbs_commons.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class User  extends BaseAuditableEntity{

    @Column(name = "name", nullable = false,updatable = true)
    private String name;

    @Column(name = "email", nullable = false,updatable = true)
    private String email;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;
}