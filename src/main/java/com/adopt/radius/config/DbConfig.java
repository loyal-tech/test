package com.adopt.radius.config;
import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import java.io.InputStream;
import java.util.Properties;

public class DbConfig {
    private static final Logger log = LoggerFactory.getLogger(DbConfig.class);
    public static final Properties properties;

    static {
        properties = new Properties();

        try {
            ClassLoader classLoader = DbConfig.class.getClassLoader();
            InputStream applicationPropertiesStream = classLoader.getResourceAsStream("application.properties");
            properties.load(applicationPropertiesStream);
        } catch (Exception e) {
            log.error("Error while fetching properties",e);
        }
    }
}
