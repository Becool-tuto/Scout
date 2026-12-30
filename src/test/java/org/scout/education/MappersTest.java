package org.scout.education;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.scout.education.contact.ContactMessage;
import org.scout.education.contact.internal.ContactMapper;
import org.scout.education.regiment.Chef;
import org.scout.education.regiment.CreateChefRequest;
import org.scout.education.regiment.Group;
import org.scout.education.regiment.Regiment;
import org.scout.education.regiment.SocialMedia;
import org.scout.education.regiment.internal.ChefMapper;
import org.scout.education.regiment.internal.RegimentMapper;

class MappersTest {

	private final ChefMapper chefMapper = Mappers.getMapper(ChefMapper.class);
	private final RegimentMapper regimentMapper = Mappers.getMapper(RegimentMapper.class);
	private final ContactMapper contactMapper = Mappers.getMapper(ContactMapper.class);

	@Test
	void chefMapperTrimsFieldsAndBuildsSocialMedia() {
		Group group = new Group("Scouts", "Outdoor", null);
		CreateChefRequest request = new CreateChefRequest(
				" Karim ", " Haddad ", " Leader ", "  +216 20 000 000 ", " ", 1L,
				" karim@example.com ", " ", "https://twitter.com/karim");

		Chef chef = chefMapper.toEntity(request, group);

		assertEquals("Karim", chef.getFirstName());
		assertEquals("Haddad", chef.getLastName());
		assertEquals("Leader", chef.getRole());
		assertEquals("+216 20 000 000", chef.getTelphone());
		assertNull(chef.getAdresse());
		assertSame(group, chef.getGroup());
		assertNotNull(chef.getLink());
		assertEquals("karim@example.com", chef.getLink().getEmail());
		assertNull(chef.getLink().getFacebook());
		assertEquals("https://twitter.com/karim", chef.getLink().getTwitter());
	}

	@Test
	void chefMapperOmitsSocialMediaWhenBlank() {
		CreateChefRequest request = new CreateChefRequest("Amine", "Ali", null, null, null, null, " ", "", null);
		Chef chef = chefMapper.toEntity(request, null);
		assertNull(chef.getLink());
		assertNull(chef.getGroup());
	}

	@Test
	void regimentMapperUpdatesFieldsAndReusesSocialMedia() {
		SocialMedia existingSocial = new SocialMedia("old@example.com", null, null, null, null);
		Regiment target = new Regiment("Old", "Old adr", "111", existingSocial, "Old bio");
		Regiment incoming = new Regiment(
				"New", "New adr", "222",
				new SocialMedia("new@example.com", "fb", "ig", null, "tw"),
				"New bio");

		regimentMapper.applyUpdate(target, incoming);

		assertEquals("New", target.getName());
		assertEquals("New adr", target.getAdresse());
		assertEquals("222", target.getTelphone());
		assertEquals("New bio", target.getWhoweare());
		assertSame(existingSocial, target.getLink());
		assertEquals("new@example.com", target.getLink().getEmail());
		assertEquals("fb", target.getLink().getFacebook());
		assertEquals("ig", target.getLink().getInstagramme());
		assertEquals("tw", target.getLink().getTwitter());
	}

	@Test
	void contactMapperNormalizesFields() {
		ContactMessage msg = new ContactMessage();
		msg.setName(" Nadia ");
		msg.setEmail(" nadia@example.com ");
		msg.setUrl("   ");
		msg.setSubject("");
		msg.setMessage(" Hello ");

		contactMapper.normalize(msg, msg);

		assertEquals("Nadia", msg.getName());
		assertEquals("nadia@example.com", msg.getEmail());
		assertNull(msg.getUrl());
		assertNull(msg.getSubject());
		assertEquals("Hello", msg.getMessage());
	}
}
