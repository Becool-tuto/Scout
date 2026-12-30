package org.scout.education.contact.internal;

import java.util.List;

import org.scout.education.contact.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IContactMessageRepo extends JpaRepository<ContactMessage, Long> {

	List<ContactMessage> findAllByOrderByCreatedAtDesc();
}
