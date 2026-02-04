package com.example.visitormanagementsystem.Service;

import com.example.visitormanagementsystem.Entity.AuditAction;
import com.example.visitormanagementsystem.Entity.AuditEntity;
import com.example.visitormanagementsystem.Entity.AuditLog;
import com.example.visitormanagementsystem.Entity.Visitor;
import com.example.visitormanagementsystem.Exception.BadRequestException;
import com.example.visitormanagementsystem.Repository.AuditLogRepository;
import com.example.visitormanagementsystem.Repository.VisitorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class VisitorService
{
    private final VisitorRepository visitorRepository;
    private final AuditLogRepository auditLogRepository;

    public  VisitorService(VisitorRepository visitorRepository, AuditLogRepository auditLogRepository, AuditLogRepository auditLogRepository1)
    {
        this.visitorRepository = visitorRepository;
        this.auditLogRepository = auditLogRepository1;
    }

    public Visitor registerVisitor(Visitor visitor)
    {

        if (visitorRepository.existsByEmail(visitor.getEmail())) {
            throw new BadRequestException("Email already registered");
        }

        if (visitorRepository.existsByIdProofNumber(visitor.getIdProofNumber())) {
            throw new BadRequestException("ID proof already registered");
        }

        Visitor savedVisitor = visitorRepository.save(visitor);

        AuditLog log = new AuditLog();

        log.setEntityName(AuditEntity.VISITOR);
        log.setEntityId(savedVisitor.getId());
        log.setAction(AuditAction.CREATE);
        log.setPerformedBy("SYSTEM");

        auditLogRepository.save(log);

        return savedVisitor;
//        boolean emailExists=visitorRepository.existsByEmail(visitor.getEmail());
//
//        boolean idProofExists=visitorRepository.existsByIdProofNumber(visitor.getIdProofNumber());
//
//        if(emailExists || idProofExists)
//        {
//            throw new RuntimeException("Visitor already exists with same email or ID proof number ");
//        }
//
//        return visitorRepository.save(visitor);


    }


}

//boolean idProofExists = visitorRepository
//        .existsByIdProofNumber(visitor.getIdProofNumber());
//
//        if (emailExists || idProofExists) {
//        throw new RuntimeException(
//                    "Visitor already exists with same email or ID proof number"
//);
//        }
//
//                return visitorRepository.save(visitor);
//    }
//            }
