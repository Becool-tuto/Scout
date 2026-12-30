package org.scout.education.regiment.internal;

import org.scout.education.regiment.Chef;
import org.scout.education.regiment.Group;
import org.scout.education.regiment.Regiment;
import org.scout.education.regiment.SocialMedia;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

	private final IRegimentRepo regimentRepo;
	private final IGroupRepo groupRepo;
	private final IChefRepo chefRepo;

	public DataInitializer(IRegimentRepo regimentRepo, IGroupRepo groupRepo, IChefRepo chefRepo) {
		this.regimentRepo = regimentRepo;
		this.groupRepo = groupRepo;
		this.chefRepo = chefRepo;
	}

	@Override
	public void run(String... args) {
		if (regimentRepo.count() > 0) {
			return;
		}

		SocialMedia regimentSocial = new SocialMedia(
				"contact@scout-education.org",
				"https://facebook.com",
				"https://instagram.com",
				null,
				"https://twitter.com");

		Regiment regiment = regimentRepo.save(new Regiment(
				"Scout Education",
				"Avenue de la Jeunesse, Tunis",
				"+216 71 000 000",
				regimentSocial,
				"Our regiment empowers young people through outdoor adventure, civic responsibility, teamwork, and community service. Every week, volunteer leaders guide our scout groups to learn practical skills, build lasting friendships, and make a positive impact."));

		Group cubs = groupRepo.save(new Group(
				"Cubs (8-11)",
				"Curiosity, games, discovery, and learning to help others in a supportive pack.",
				regiment));
		Group scouts = groupRepo.save(new Group(
				"Scouts (12-15)",
				"Camping, leadership challenges, first aid, and teamwork projects across nature.",
				regiment));
		Group rovers = groupRepo.save(new Group(
				"Rovers (16+)",
				"Community service initiatives, mentoring younger units, and civic leadership.",
				regiment));

		chefRepo.save(new Chef(
				"Amine", "Ben Ali", "Regiment Leader",
				new SocialMedia("amine@scout-education.org", "https://facebook.com", null, null, "https://twitter.com"),
				"Tunis", "+216 20 100 101", rovers));
		chefRepo.save(new Chef(
				"Salma", "Trabelsi", "Scouts Leader",
				new SocialMedia("salma@scout-education.org", "https://facebook.com", null, null, "https://twitter.com"),
				"Tunis", "+216 20 100 102", scouts));
		chefRepo.save(new Chef(
				"Youssef", "Gharbi", "Cubs Leader",
				new SocialMedia("youssef@scout-education.org", "https://facebook.com", null, null, "https://twitter.com"),
				"Tunis", "+216 20 100 103", cubs));
		chefRepo.save(new Chef(
				"Ines", "Mansouri", "Activities Coordinator",
				new SocialMedia("ines@scout-education.org", "https://facebook.com", null, null, "https://twitter.com"),
				"Tunis", "+216 20 100 104", scouts));
	}
}
