package com.example.visitormanagementsystem.Service;

import com.example.visitormanagementsystem.Entity.*;
import com.example.visitormanagementsystem.Exception.BadRequestException;
import com.example.visitormanagementsystem.Exception.ResourceNotFoundException;
import com.example.visitormanagementsystem.Repository.AuditLogRepository;
import com.example.visitormanagementsystem.Repository.UserRepository;
import com.example.visitormanagementsystem.Repository.VisitRepository;
import com.example.visitormanagementsystem.Repository.VisitorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class VisitService
{
    private final VisitRepository visitRepository;
    private final VisitorRepository visitorRepository;
    private final UserRepository userRepository;
    private final AuditLogRepository auditLogRepository;

    public VisitService(VisitRepository visitRepository,
                        VisitorRepository visitorRepository,
                        UserRepository userRepository,
                        AuditLogRepository auditLogRepository)
    {
        this.visitRepository = visitRepository;
        this.visitorRepository = visitorRepository;
        this.userRepository = userRepository;
        this.auditLogRepository = auditLogRepository;
    }

    //Create or schedule a visit
    public Visit createVisit(Long VisitorId, Long hostId, VisitPurpose purpose)
    {
        Visitor visitor = visitorRepository.findById(VisitorId).orElseThrow(() -> new ResourceNotFoundException("Visitor Not Found"));

        User host = userRepository.findById(hostId).orElseThrow(() -> new RuntimeException("Host(User) Not Found"));

        Visit visit = new Visit();

        visit.setVisitor(visitor);
        visit.setHost(host);
        visit.setPurpose(purpose);
        visit.setVisitStatus(VisitStatus.SCHEDULED);

        Visit savedVisit=visitRepository.save(visit);

        saveAudit(AuditEntity.VISIT,savedVisit.getId(),AuditAction.CREATE,host.getEmail(),savedVisit);


        return savedVisit;

    }

    /**
     * Check-in visitor
     * Business Rule:
     * - A visitor cannot have more than one ACTIVE visit
     */

    public Visit checkIn(Long visitId)
    {
        Visit visit =visitRepository.findById(visitId).orElseThrow(()->new ResourceNotFoundException("Visit not found with id " +visitId));

        if(visit.getVisitStatus() != VisitStatus.SCHEDULED)
        {
            throw new  BadRequestException("Only scheduled visits can be checked in");
        }

        //boolean hasActiveVisit=visitRepository.existsByVisitorAndVisitStatus(visit.getVisitor(),VisitStatus.ACTIVE);

        if (visitRepository.existsByVisitorAndVisitStatus(
                visit.getVisitor(), VisitStatus.ACTIVE)) {
            throw new BadRequestException("Visitor already has an active visit");
        }
//
//        if (visit.getVisitStatus() == VisitStatus.ACTIVE)
//        {
//            throw new BadRequestException("Visitor Already Has an  Active Visit");
//        }

        visit.setVisitStatus(VisitStatus.ACTIVE);
        visit.setCheckInTime(LocalDateTime.now());

        Visit updatedVisit =visitRepository.save(visit);

        saveAudit(AuditEntity.VISIT,updatedVisit.getId(),AuditAction.CHECK_IN,visit.getHost().getEmail(),updatedVisit);

        return updatedVisit;

    }


    /**
     * Check-out visitor
     */

    public Visit checkOut(Long visitId)
    {
        Visit visit=visitRepository.findById(visitId).orElseThrow(()->new ResourceNotFoundException("Visit Not Found"));


        if (visit.getVisitStatus() != VisitStatus.ACTIVE) {
            throw new BadRequestException("Only active visits can be checked out");
        }
        visit.setVisitStatus(VisitStatus.COMPLETED);
        visit.setCheckOutTime(LocalDateTime.now());

        Visit updatedVisit =visitRepository.save(visit);

        saveAudit(AuditEntity.VISIT,updatedVisit.getId(),AuditAction.CHECK_OUT,visit.getHost().getEmail(),updatedVisit);

        return updatedVisit;

    }

    //Common Audit Method
    private void saveAudit (AuditEntity entity,
                            Long entityId ,
                            AuditAction action,
                            String performedBy,
                            Visit visit)
    {
        AuditLog log=new AuditLog();

        log.setEntityName(entity);
        log.setEntityId(entityId);
        log.setAction(action);
        log.setPerformedBy(performedBy);
        log.setVisit(visit);


        auditLogRepository.save(log);
    }

    public void cancelVisit(Long visitId) {

        Visit visit = visitRepository.findById(visitId)
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found"));

        if (visit.getVisitStatus() == VisitStatus.COMPLETED) {
            throw new BadRequestException("Completed visit cannot be cancelled");
        }

        visit.setVisitStatus(VisitStatus.CANCELLED);
        visitRepository.save(visit);

        saveAudit(
                AuditEntity.VISIT,
                visit.getId(),
                AuditAction.CANCEL,
                visit.getHost().getEmail(),
                visit
        );
    }


//    auditLogService.log(
//            "Visit",
//            visit.getId(),
//            "CHECK_IN",
//            SecurityContextHolder.getContext().getAuthentication().getName()
//);

//    notificationService.sendCheckInNotification(
//            visit.getVisitor().getEmail()
//);
}
