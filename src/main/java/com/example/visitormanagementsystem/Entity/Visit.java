package com.example.visitormanagementsystem.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "visits")
public class Visit
{

    //Primary Key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // Many visits can belong to one visitor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visitor_id",nullable = false)
    private Visitor visitor;

    // Many visits can belong to one host (staff/user)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "host_id", nullable = false)
    private User host;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VisitPurpose purpose;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VisitStatus visitStatus;

    @Column(name = "check_in_time")
    private LocalDateTime checkInTime;

    @Column(name = "check_out_time")
    private LocalDateTime checkOutTime;


    //Audit Logs related to this visit
//    @OneToMany(mappedBy = "visit", cascade = CascadeType.ALL)
//    private List<AuditLog> auditLogs;

    public Visit() {
    }

    public Visit(Visitor visitor, User host, VisitPurpose purpose,VisitStatus visitStatus)
    {
        this.visitor = visitor;
        this.host = host;
        this.purpose = purpose;
        this.visitStatus = visitStatus;
        this.checkInTime = checkInTime;
        // this.checkOutTime = checkOutTime;
        // List<AuditLog> auditLogs
        // this.auditLogs = auditLogs;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Visitor getVisitor() {
        return visitor;
    }

    public void setVisitor(Visitor visitor) {
        this.visitor = visitor;
    }

    public User getHost() {
        return host;
    }

    public void setHost(User host) {
        this.host = host;
    }

    public VisitPurpose getPurpose() {
        return purpose;
    }

    public void setPurpose(VisitPurpose purpose) {
        this.purpose = purpose;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(LocalDateTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public LocalDateTime getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(LocalDateTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public VisitStatus getVisitStatus() {
        return visitStatus;
    }

    public void setVisitStatus(VisitStatus visitStatus) {
        this.visitStatus = visitStatus;
    }




//    public List<AuditLog> getAuditLogs() {
//        return auditLogs;
//    }
//
//    public void setAuditLogs(List<AuditLog> auditLogs) {
//        this.auditLogs = auditLogs;
//    }
//
//    @Override
//    public String toString() {
//        return "Visit{" +
//                "id=" + id +
//                ", visitor=" + visitor +
//                ", host=" + host +
//                ", purpose=" + purpose +
//                ", checkInTime=" + checkInTime +
//                ", checkOutTime=" + checkOutTime +
//                ", visitStatus=" + visitStatus +
//             //   ", auditLogs=" + auditLogs +
//                '}';
//    }
}
