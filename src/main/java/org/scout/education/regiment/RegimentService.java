package org.scout.education.regiment;

import java.util.List;
import java.util.Optional;

import org.scout.education.regiment.internal.IChefRepo;
import org.scout.education.regiment.internal.IGroupRepo;
import org.scout.education.regiment.internal.IRegimentRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class RegimentService {

	private final IRegimentRepo regimentRepo;
	private final IGroupRepo groupRepo;
	private final IChefRepo chefRepo;

	public RegimentService(IRegimentRepo regimentRepo, IGroupRepo groupRepo, IChefRepo chefRepo) {
		this.regimentRepo = regimentRepo;
		this.groupRepo = groupRepo;
		this.chefRepo = chefRepo;
	}

	public Regiment getPrimaryRegiment() {
		return regimentRepo.findAll().stream().findFirst().orElse(null);
	}

	public List<Group> getAllGroups() {
		return groupRepo.findAll();
	}

	public Optional<Group> findGroupById(Long id) {
		return groupRepo.findById(id);
	}

	public List<Chef> getAllChefs() {
		return chefRepo.findAll();
	}

	@Transactional
	public Regiment updateRegiment(Regiment incoming) {
		Regiment regiment = getPrimaryRegiment();
		if (regiment == null) {
			regiment = new Regiment();
		}
		regiment.setName(incoming.getName());
		regiment.setAdresse(incoming.getAdresse());
		regiment.setTelphone(incoming.getTelphone());
		regiment.setWhoweare(incoming.getWhoweare());

		SocialMedia social = regiment.getLink();
		if (social == null) {
			social = new SocialMedia();
		}
		if (incoming.getLink() != null) {
			social.setEmail(incoming.getLink().getEmail());
			social.setFacebook(incoming.getLink().getFacebook());
			social.setInstagramme(incoming.getLink().getInstagramme());
			social.setTwitter(incoming.getLink().getTwitter());
			social.setGplus(incoming.getLink().getGplus());
		}
		regiment.setLink(social);
		return regimentRepo.save(regiment);
	}

	@Transactional
	public Group createGroup(String name, String description) {
		Group group = new Group(name.trim(), description != null ? description.trim() : "", getPrimaryRegiment());
		return groupRepo.save(group);
	}

	@Transactional
	public void deleteGroup(Long id) {
		groupRepo.findById(id).ifPresent(group -> {
			for (Chef chef : group.getChefs()) {
				chef.setGroup(null);
				chefRepo.save(chef);
			}
			groupRepo.delete(group);
		});
	}

	@Transactional
	public Chef createChef(String firstName, String lastName, String role, String telphone, String adresse, Long groupId, String email, String facebook, String twitter) {
		Group group = groupId != null ? groupRepo.findById(groupId).orElse(null) : null;
		SocialMedia social = null;
		if (hasText(email) || hasText(facebook) || hasText(twitter)) {
			social = new SocialMedia(trimOrNull(email), trimOrNull(facebook), null, null, trimOrNull(twitter));
		}
		Chef chef = new Chef(
				firstName.trim(),
				lastName.trim(),
				trimOrNull(role),
				social,
				trimOrNull(adresse),
				trimOrNull(telphone),
				group);
		return chefRepo.save(chef);
	}

	@Transactional
	public void deleteChef(Long id) {
		chefRepo.deleteById(id);
	}

	private static boolean hasText(String value) {
		return value != null && !value.isBlank();
	}

	private static String trimOrNull(String value) {
		return hasText(value) ? value.trim() : null;
	}
}
