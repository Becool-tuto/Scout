package org.scout.education;

import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:scout;DB_CLOSE_DELAY=-1",
		"spring.datasource.username=sa",
		"spring.datasource.password="
})
public class RegimentEducationApplicationTests {

	@Test
	public void contextLoads() {
	}

}
