package com.example.visitormanagementsystem.Service;

import com.example.visitormanagementsystem.Entity.AuditAction;
import com.example.visitormanagementsystem.Entity.AuditEntity;
import com.example.visitormanagementsystem.Entity.AuditLog;
import com.example.visitormanagementsystem.Entity.Visit;
import com.example.visitormanagementsystem.Repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditLogService
{
    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void log(AuditEntity entity, Long entityId, AuditAction action, String performedBy, Visit visit)
    {
        AuditLog log = new AuditLog();

        log.setEntityName(entity);
        log.setEntityId(entityId);
        log.setAction(action);
        log.setPerformedBy(performedBy);
        log.setVisit(visit);


        auditLogRepository.save(log);


    }
}
