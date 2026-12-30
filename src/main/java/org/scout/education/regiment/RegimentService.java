package org.scout.education.regiment;

import java.util.List;
import java.util.Optional;

import org.scout.education.regiment.internal.ChefMapper;
import org.scout.education.regiment.internal.IChefRepo;
import org.scout.education.regiment.internal.IGroupRepo;
import org.scout.education.regiment.internal.IRegimentRepo;
import org.scout.education.regiment.internal.RegimentMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class RegimentService {

	private final IRegimentRepo regimentRepo;
	private final IGroupRepo groupRepo;
	private final IChefRepo chefRepo;
	private final ChefMapper chefMapper;
	private final RegimentMapper regimentMapper;

	public RegimentService(
			IRegimentRepo regimentRepo,
			IGroupRepo groupRepo,
			IChefRepo chefRepo,
			ChefMapper chefMapper,
			RegimentMapper regimentMapper) {
		this.regimentRepo = regimentRepo;
		this.groupRepo = groupRepo;
		this.chefRepo = chefRepo;
		this.chefMapper = chefMapper;
		this.regimentMapper = regimentMapper;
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
		regimentMapper.applyUpdate(regiment, incoming);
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
	public Chef createChef(CreateChefRequest request) {
		Group group = request.groupId() != null ? groupRepo.findById(request.groupId()).orElse(null) : null;
		Chef chef = chefMapper.toEntity(request, group);
		return chefRepo.save(chef);
	}

	@Transactional
	public void deleteChef(Long id) {
		chefRepo.deleteById(id);
	}
}
