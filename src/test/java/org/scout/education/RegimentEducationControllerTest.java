package org.scout.education;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.scout.education.contact.ContactService;
import org.scout.education.regiment.RegimentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:scout-mvc;DB_CLOSE_DELAY=-1",
		"spring.datasource.username=sa",
		"spring.datasource.password="
})
@AutoConfigureMockMvc
public class RegimentEducationControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ContactService contactService;

	@Autowired
	private RegimentService regimentService;

	@Test
	void rootRedirectsToHome() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/RegimentEducation"));
	}

	@Test
	void mainPagesRenderSeededContent() throws Exception {
		mockMvc.perform(get("/RegimentEducation"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Scout Education")))
				.andExpect(content().string(containsString("Cubs (8-11)")));

		mockMvc.perform(get("/RegimentEducation/about"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Amine Ben Ali")));

		mockMvc.perform(get("/RegimentEducation/blog"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Annual Summer Camp Highlights")));

		mockMvc.perform(get("/RegimentEducation/blog/single"))
				.andExpect(status().isOk());

		mockMvc.perform(get("/RegimentEducation/contact"))
				.andExpect(status().isOk());

		mockMvc.perform(get("/RegimentEducation/admin"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Manage Regiment")));
	}

	@Test
	void contactFormPersistsMessage() throws Exception {
		int before = contactService.getAllMessages().size();
		mockMvc.perform(post("/RegimentEducation/contact")
						.param("name", "Nadia")
						.param("email", "nadia@example.com")
						.param("subject", "Joining")
						.param("message", "How can I register?"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/RegimentEducation/contact"))
				.andExpect(flash().attributeExists("successMessage"));
		assertEquals(before + 1, contactService.getAllMessages().size());
	}

	@Test
	void adminCanCreateGroup() throws Exception {
		int before = regimentService.getAllGroups().size();
		mockMvc.perform(post("/RegimentEducation/admin/groups")
						.param("name", "Beavers (6-7)")
						.param("description", "Fun intro to scouting"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/RegimentEducation/admin"))
				.andExpect(flash().attributeExists("successMessage"));
		assertEquals(before + 1, regimentService.getAllGroups().size());
	}

	@Test
	void adminCanCreateChefUsingRecordBinding() throws Exception {
		int before = regimentService.getAllChefs().size();
		Long groupId = regimentService.getAllGroups().get(0).getId();
		mockMvc.perform(post("/RegimentEducation/admin/chefs")
						.param("firstName", "Karim")
						.param("lastName", "Haddad")
						.param("role", "Assistant Leader")
						.param("telphone", "+216 20 200 200")
						.param("adresse", "Sfax")
						.param("groupId", groupId.toString())
						.param("email", "karim@example.com"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/RegimentEducation/admin"))
				.andExpect(flash().attributeExists("successMessage"));
		assertEquals(before + 1, regimentService.getAllChefs().size());
	}
}
