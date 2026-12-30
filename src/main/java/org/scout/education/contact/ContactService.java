package org.scout.education.contact;

import java.util.List;

import org.scout.education.contact.internal.IContactMessageRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ContactService {

	private final IContactMessageRepo contactMessageRepo;

	public ContactService(IContactMessageRepo contactMessageRepo) {
		this.contactMessageRepo = contactMessageRepo;
	}

	public List<ContactMessage> getAllMessages() {
		return contactMessageRepo.findAllByOrderByCreatedAtDesc();
	}

	@Transactional
	public ContactMessage saveMessage(ContactMessage message) {
		message.setName(message.getName().trim());
		message.setEmail(message.getEmail().trim());
		message.setUrl(trimOrNull(message.getUrl()));
		message.setSubject(trimOrNull(message.getSubject()));
		message.setMessage(message.getMessage().trim());
		return contactMessageRepo.save(message);
	}

	private static String trimOrNull(String value) {
		return (value != null && !value.isBlank()) ? value.trim() : null;
	}
}
