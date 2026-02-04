package com.example.visitormanagementsystem.Controller;


import com.example.visitormanagementsystem.DTO.VisitRequest;
import com.example.visitormanagementsystem.Entity.Visit;
import com.example.visitormanagementsystem.Entity.VisitPurpose;
import com.example.visitormanagementsystem.Service.VisitService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/visits")
public class VisitController
{
    private final VisitService visitService;

    public VisitController(VisitService visitService) {
        this.visitService = visitService;
    }

    //Create or Schedule a new visit
//
//    @PostMapping("/create")
//    public ResponseEntity<Visit> createVisit(
//            @RequestParam Long visitorId,
//            @RequestParam Long hostId,
//            @RequestParam VisitPurpose visitPurpose)
//    {
//        Visit visit=visitService.createVisit(visitorId, hostId, visitPurpose);
//        return new ResponseEntity<>(visit, HttpStatus.CREATED);
//    }

    /**
     * Schedule a new visit
     * Roles allowed: STAFF, ADMIN
     */
    @PreAuthorize("hasAnyRole('STAFF','ADMIN')")
    @PostMapping("/schedule")
    public ResponseEntity<Visit> scheduleVisit(@RequestBody VisitRequest request)
    {
        Visit visit=visitService.createVisit( request.getVisitorId(),
                request.getHostId(),
                request.getPurpose()
        );
        return new ResponseEntity<>(visit, HttpStatus.CREATED);
    }


    /**
     * Check-in a visitor
     * Roles allowed: STAFF only
     */
    @PreAuthorize("hasRole('STAFF')")
    @PutMapping("/{visitId}/check-in")
    public ResponseEntity<Visit> checkIn(@PathVariable Long visitId)
    {

        Visit visit=visitService.checkIn(visitId);
        return ResponseEntity.ok(visit);
    }

    /**
     * Check-out a visitor
     * Roles allowed: STAFF only
     */
    @PreAuthorize("hasRole('STAFF')")
    @PutMapping("/{visitId}/check-out")
    public ResponseEntity<Visit> checkOut(@PathVariable Long visitId)
    {
        Visit visit=visitService.checkOut(visitId);
        return ResponseEntity.ok(visit);
    }


    /**
     * Cancel a visit
     * Roles allowed: ADMIN only
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{visitId}/cancel")
    public ResponseEntity<Void> cancelVisit(@PathVariable Long visitId)
    {
        visitService.cancelVisit(visitId);
        return ResponseEntity.noContent().build();
    }


}
