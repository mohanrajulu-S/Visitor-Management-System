package com.example.visitormanagementsystem.Entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Entity name : VISIT ,VISITOR,USER
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuditEntity entityName;

    //ID of the entity
    @Column(nullable = false)
    private Long entityId;

    //Action performed :CREATE ,CHECK-IN ,CHECK-OUT
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuditAction action;

    //Who performed the action(
    @Column(nullable = false)
    private String performedBy;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visit_id")
    private Visit visit;

    public AuditLog() {
    }

    public AuditLog(AuditEntity entityName, Long entityId, AuditAction action, String performedBy,Visit visit) {
        this.entityName = entityName;
        this.entityId = entityId;
        this.action = action;
        this.performedBy = performedBy;
        this.visit = visit;
    }

    @PrePersist
    public void prePersist()
    {
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AuditEntity getEntityName() {
        return entityName;
    }

    public void setEntityName(AuditEntity entityName) {
        this.entityName = entityName;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public AuditAction getAction() {
        return action;
    }

    public void setAction(AuditAction action) {
        this.action = action;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Visit getVisit() {
        return visit;
    }

    public void setVisit(Visit visit) {
        this.visit = visit;
    }

//    @Override
//    public String toString() {
//        return "AuditLog{" +
//                "id=" + id +
//                ", entityName='" + entityName + '\'' +
//                ", entityId=" + entityId +
//                ", action='" + action + '\'' +
//                ", performedBy='" + performedBy + '\'' +
//                ", timestamp=" + timestamp +
//                '}';
//    }
}
