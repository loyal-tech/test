package com.adopt.radius.services;


import com.adopt.radius.entity.ConfigurationService;
import com.adopt.radius.kafka.message.SaveClientServMessge;

public interface ConfigurationServices {

    void addUpdateConfiguration(SaveClientServMessge message);

    ConfigurationService addConfigurationService(SaveClientServMessge message);

    ConfigurationService updateConfigurationService(SaveClientServMessge message, ConfigurationService configurationService);
}
