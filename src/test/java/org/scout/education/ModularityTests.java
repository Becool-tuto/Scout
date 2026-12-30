package org.scout.education;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModularityTests {

	@Test
	void verifiesModularStructure() {
		ApplicationModules modules = ApplicationModules.of(RegimentEducationApplication.class);
		modules.verify();

		assertTrue(modules.getModuleByName("regiment").isPresent());
		assertTrue(modules.getModuleByName("contact").isPresent());
		assertTrue(modules.getModuleByName("web").isPresent());
	}
}
