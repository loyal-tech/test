package com.adopt.radius;

import com.adopt.radius.aaa.db.DataSource;
import com.adopt.radius.aaa.server.RadiusAAAServer;
import com.adopt.radius.aaa.snmp.SNMPCounters;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.snmp4j.smi.UdpAddress;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AdoptRadiusPostStartup implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) throws Exception {
        final Logger log = LoggerFactory.getLogger(AdoptRadiusPostStartup.class);


        SNMPCounters snmpCounters = new SNMPCounters();
        try {
            //init.setPropertiesInNonSpringClass();

            log.warn("***** Adopt Radius Service Starting *****");
            DataSource.setupDataSource();
            RadiusAAAServer radiusAAAServer = new RadiusAAAServer();
            radiusAAAServer.startServer();
            log.warn("***** Adopt Radius Service Started *****");

            log.warn("***** Adopt SNMP Starting *****");
            snmpCounters.listen(new UdpAddress("0.0.0.0/1615"));
            log.warn("***** Adopt SNMP Started *****");
        } catch (Exception e) {
            log.error("Error to start AAA Radius: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
