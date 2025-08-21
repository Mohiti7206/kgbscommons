package com.ids.kgbs_commons.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseAuditableEntity extends BaseIdEntity{

    @Column(name = "created_on", insertable = true, updatable = false, nullable = false)
    private LocalDateTime createdOn;

    @Column(name = "modified_on", insertable = false, updatable = true)
    private LocalDateTime modifiedOn;

    @ManyToOne
    @JoinColumn(name = "created_by", updatable = false)
    private User createdBy;

    @ManyToOne
    @JoinColumn(name = "modified_by")
    private User modifiedBy;

    @Column(name = "status",nullable = false)
    private boolean status;

}
