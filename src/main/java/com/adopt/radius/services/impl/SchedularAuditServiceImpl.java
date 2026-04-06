package com.adopt.radius.services.impl;

import com.adopt.radius.entity.SchedularAudit;
import com.adopt.radius.repository.SchedularAuditRepository;
import com.adopt.radius.services.SchedularAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SchedularAuditServiceImpl implements SchedularAuditService {

    @Autowired
    private SchedularAuditRepository schedularAuditRepository;

    @Override
    public void saveEntity(SchedularAudit schedularAudit) {
        schedularAuditRepository.save(schedularAudit);
    }
}
