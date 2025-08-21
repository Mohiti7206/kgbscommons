package com.ids.kgbs_commons.entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
public class Location extends BaseAuditableEntity {

    @Column(name = "name", nullable = false,updatable = true)
    private String name;

    @OneToMany(mappedBy = "location")
    private List<User> user;
}
