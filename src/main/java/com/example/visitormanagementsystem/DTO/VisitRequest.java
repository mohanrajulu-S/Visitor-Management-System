package com.example.visitormanagementsystem.DTO;

import com.example.visitormanagementsystem.Entity.VisitPurpose;

public class VisitRequest
{
    private Long visitorId;
    private Long hostId;
    private VisitPurpose purpose;

    public Long getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(Long visitorId) {
        this.visitorId = visitorId;
    }

    public Long getHostId() {
        return hostId;
    }

    public void setHostId(Long hostId) {
        this.hostId = hostId;
    }

    public VisitPurpose getPurpose() {
        return purpose;
    }

    public void setPurpose(VisitPurpose purpose) {
        this.purpose = purpose;
    }
}
