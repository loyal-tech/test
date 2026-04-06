package com.adopt.radius;

import com.adopt.radius.kafka.KafkaMessageReceiver;
import com.adopt.radius.services.impl.CacheConfigServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.apache.catalina.connector.Connector;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.servlet.server.ServletWebServerFactory;
import org.springframework.context.annotation.Bean;

import javax.annotation.PostConstruct;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootApplication 
@EnableDiscoveryClient
@EnableScheduling
//@EnableGlobalMethodSecurity(prePostEnabled = true)
@EnableCaching
@EnableFeignClients
public class AdoptRadiusApplication {
	@Autowired
	private CacheConfigServiceImpl cacheConfigService;

	@Autowired
	KafkaMessageReceiver kafkaMessageReceiver;

	public static void main(String[] args) {
		SpringApplication.run(AdoptRadiusApplication.class, args);
	}

	@PostConstruct
	public void init() {
		// Reload cache
		cacheConfigService.reloadCache();
		// Use ExecutorService to manage the thread pool
		ExecutorService executorService = Executors.newSingleThreadExecutor();
		executorService.submit(kafkaMessageReceiver);
	}
}
