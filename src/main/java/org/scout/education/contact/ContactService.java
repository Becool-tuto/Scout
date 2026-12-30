package org.scout.education.contact;

import java.util.List;

import org.scout.education.contact.internal.ContactMapper;
import org.scout.education.contact.internal.IContactMessageRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ContactService {

	private final IContactMessageRepo contactMessageRepo;
	private final ContactMapper contactMapper;

	public ContactService(IContactMessageRepo contactMessageRepo, ContactMapper contactMapper) {
		this.contactMessageRepo = contactMessageRepo;
		this.contactMapper = contactMapper;
	}

	public List<ContactMessage> getAllMessages() {
		return contactMessageRepo.findAllByOrderByCreatedAtDesc();
	}

	@Transactional
	public ContactMessage saveMessage(ContactMessage message) {
		contactMapper.normalize(message, message);
		return contactMessageRepo.save(message);
	}
}
