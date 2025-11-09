package com.example.Etudiant_Service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import com.example.Etudiant_Service.config.RsaKeys;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.Etudiant_Service.FeignClient")
@EnableConfigurationProperties(RsaKeys.class)    // ✅ IMPORTANT
public class EtudiantServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EtudiantServiceApplication.class, args);
	}
}
