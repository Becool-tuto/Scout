package org.scout.education;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.modulith.Modulithic;

@Modulithic(systemName = "Scout Education")
@SpringBootApplication
public class RegimentEducationApplication {

	public static void main(String[] args) {
		SpringApplication.run(RegimentEducationApplication.class, args);
	}
}
