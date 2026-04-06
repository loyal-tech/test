package com.adopt.radius.services.impl;

import com.adopt.radius.entity.ConfigurationService;
import com.adopt.radius.kafka.message.SaveClientServMessge;
import com.adopt.radius.kafka.message.SyncClientServiceMessage;
import com.adopt.radius.mvno.Repository.MvnoRepository;
import com.adopt.radius.repository.ConfigurationServiceRepository;
import com.adopt.radius.services.ConfigurationServices;
import com.adopt.radius.utils.CustomValidationException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ConfigurationServicesImpl implements ConfigurationServices {

    private static Log log = LogFactory.getLog(ConfigurationServicesImpl.class);

    @Autowired
    private ConfigurationServiceRepository serviceRepository;

    @Autowired
    private MvnoRepository mvnoRepository;

    @Override
    public void addUpdateConfiguration(SaveClientServMessge message) {
        if(message.getId() != null) {
            Optional<ConfigurationService> systemConfigurationMessage = serviceRepository.findByNameAndMvnoId(message.getName(), message.getMvnoId());
            if(systemConfigurationMessage.isPresent()) {
                updateConfigurationService(message, systemConfigurationMessage.get());
            } else {
                addConfigurationService(message);
            }
        }
    }

    @Override
    public ConfigurationService addConfigurationService(SaveClientServMessge message) {
        ConfigurationService service = new ConfigurationService(message);
        return serviceRepository.save(service);
    }

    @Override
    public ConfigurationService updateConfigurationService(SaveClientServMessge message, ConfigurationService configurationService) {
        ConfigurationService service = new ConfigurationService(message, configurationService.getId());
        serviceRepository.save(service);
        return null;
    }

    public void syncSharedClientService(SyncClientServiceMessage message) throws Exception{
        try {

            List<ConfigurationService> clientServiceList = new ArrayList<ConfigurationService>();

            for (SaveClientServMessge saveClientServMessge : message.getClientServiceList()) {
                ConfigurationService clientService = new ConfigurationService();
                clientService.setId(saveClientServMessge.getId().longValue());
                clientService.setName(saveClientServMessge.getName());
                clientService.setValue(saveClientServMessge.getValue());
                clientService.setMvnoId(saveClientServMessge.getMvnoId());

                clientServiceList.add(clientService);
            }

            Integer mvnoId = message.getMvnoId();

            if (mvnoId == 1) {
                // SuperAdmin: update only itself
                syncForSingleMvno(clientServiceList, 1, true, true);

                // SuperAdmin: insert for all MVNOs id service not present
                List<Long> allMvnoIds = mvnoRepository.findAllMvnoId();
                for (Long innerMvnoId : allMvnoIds) {
                    if (innerMvnoId != 1) {
                        syncForSingleMvno(clientServiceList, innerMvnoId.intValue(), false, true);
                    }
                }
            } else {
                // Normal MVNO: update/insert only for itself
                syncForSingleMvno(clientServiceList, mvnoId, true, true);
            }

            log.info("Client Service Sync successfully");
        } catch (CustomValidationException e) {
            log.error("Unable to create client service with name");
        }
    }

    private void syncForSingleMvno(List<ConfigurationService> clientServiceList, int mvnoId, boolean allowUpdate, boolean allowInsert) {

        for (ConfigurationService service : clientServiceList) {
            ConfigurationService existing = serviceRepository.findByNameAndMvnoId(service.getName(), mvnoId).isPresent()
                    ? serviceRepository.findByNameAndMvnoId(service.getName(), mvnoId).get()
                    : null;

            if (existing != null && allowUpdate) {
                // Update
                existing.setValue(service.getValue());
                serviceRepository.save(existing);

                log.info("Updated ClientService " + service.getName() + " for mvnoId " + mvnoId);

            } else if (existing == null && allowInsert) {
                // Insert
                ConfigurationService newService = new ConfigurationService();
                Integer newId = serviceRepository.findlast()+1;
                newService.setId(newId.longValue());
                newService.setName(service.getName());
                newService.setValue(service.getValue());
                newService.setMvnoId(mvnoId);

                serviceRepository.save(newService);

                log.info("Inserted ClientService " + service.getName() + " for mvnoId " + mvnoId);
            }
        }
    }
}
