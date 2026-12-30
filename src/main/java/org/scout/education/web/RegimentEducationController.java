package org.scout.education.web;

import org.scout.education.contact.ContactMessage;
import org.scout.education.contact.ContactService;
import org.scout.education.regiment.Regiment;
import org.scout.education.regiment.RegimentService;
import org.scout.education.regiment.SocialMedia;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegimentEducationController {

	private final RegimentService regimentService;
	private final ContactService contactService;

	public RegimentEducationController(RegimentService regimentService, ContactService contactService) {
		this.regimentService = regimentService;
		this.contactService = contactService;
	}

	@GetMapping("/")
	public String root() {
		return "redirect:/RegimentEducation";
	}

	@GetMapping("/RegimentEducation")
	public String homepage(Model model) {
		populateCommon(model, "home");
		model.addAttribute("groups", regimentService.getAllGroups());
		model.addAttribute("chefs", regimentService.getAllChefs());
		return "index";
	}

	@GetMapping("/RegimentEducation/about")
	public String about(Model model) {
		populateCommon(model, "about");
		model.addAttribute("groups", regimentService.getAllGroups());
		model.addAttribute("chefs", regimentService.getAllChefs());
		return "about";
	}

	@GetMapping("/RegimentEducation/blog")
	public String blog(Model model) {
		populateCommon(model, "blog");
		model.addAttribute("groups", regimentService.getAllGroups());
		return "blog";
	}

	@GetMapping("/RegimentEducation/blog/single")
	public String single(Model model) {
		populateCommon(model, "blog");
		return "single";
	}

	@GetMapping("/RegimentEducation/contact")
	public String contact(Model model) {
		populateCommon(model, "contact");
		if (!model.containsAttribute("contactMessage")) {
			model.addAttribute("contactMessage", new ContactMessage());
		}
		return "contact";
	}

	@PostMapping("/RegimentEducation/contact")
	public String submitContact(
			@ModelAttribute("contactMessage") ContactMessage contactMessage,
			RedirectAttributes redirectAttributes) {
		if (isBlank(contactMessage.getName())
				|| isBlank(contactMessage.getEmail())
				|| !contactMessage.getEmail().contains("@")
				|| isBlank(contactMessage.getMessage())) {
			redirectAttributes.addFlashAttribute("errorMessage", "Please fill in your name, a valid email address, and your message.");
			redirectAttributes.addFlashAttribute("contactMessage", contactMessage);
			return "redirect:/RegimentEducation/contact";
		}

		contactService.saveMessage(contactMessage);
		redirectAttributes.addFlashAttribute("successMessage", "Thank you! Your message has been received.");
		return "redirect:/RegimentEducation/contact";
	}

	@GetMapping("/RegimentEducation/admin")
	public String admin(Model model) {
		populateCommon(model, "admin");
		Regiment regiment = regimentService.getPrimaryRegiment();
		if (regiment == null) {
			regiment = new Regiment();
		}
		if (regiment.getLink() == null) {
			regiment.setLink(new SocialMedia());
		}
		model.addAttribute("regimentForm", regiment);
		model.addAttribute("groups", regimentService.getAllGroups());
		model.addAttribute("chefs", regimentService.getAllChefs());
		model.addAttribute("messages", contactService.getAllMessages());
		return "admin";
	}

	@PostMapping("/RegimentEducation/admin/regiment")
	public String updateRegiment(
			@ModelAttribute("regimentForm") Regiment regimentForm,
			RedirectAttributes redirectAttributes) {
		if (isBlank(regimentForm.getName())) {
			redirectAttributes.addFlashAttribute("errorMessage", "Regiment name is required.");
			return "redirect:/RegimentEducation/admin";
		}
		regimentService.updateRegiment(regimentForm);
		redirectAttributes.addFlashAttribute("successMessage", "Regiment details updated.");
		return "redirect:/RegimentEducation/admin";
	}

	@PostMapping("/RegimentEducation/admin/groups")
	public String addGroup(
			@RequestParam("name") String name,
			@RequestParam(value = "description", required = false) String description,
			RedirectAttributes redirectAttributes) {
		if (isBlank(name)) {
			redirectAttributes.addFlashAttribute("errorMessage", "Group name is required.");
			return "redirect:/RegimentEducation/admin";
		}
		regimentService.createGroup(name, description);
		redirectAttributes.addFlashAttribute("successMessage", "Group added.");
		return "redirect:/RegimentEducation/admin";
	}

	@PostMapping("/RegimentEducation/admin/groups/{id}/delete")
	public String deleteGroup(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
		regimentService.deleteGroup(id);
		redirectAttributes.addFlashAttribute("successMessage", "Group deleted.");
		return "redirect:/RegimentEducation/admin";
	}

	@PostMapping("/RegimentEducation/admin/chefs")
	public String addChef(
			@RequestParam("firstName") String firstName,
			@RequestParam("lastName") String lastName,
			@RequestParam(value = "role", required = false) String role,
			@RequestParam(value = "telphone", required = false) String telphone,
			@RequestParam(value = "adresse", required = false) String adresse,
			@RequestParam(value = "groupId", required = false) Long groupId,
			@RequestParam(value = "email", required = false) String email,
			@RequestParam(value = "facebook", required = false) String facebook,
			@RequestParam(value = "twitter", required = false) String twitter,
			RedirectAttributes redirectAttributes) {
		if (isBlank(firstName) || isBlank(lastName)) {
			redirectAttributes.addFlashAttribute("errorMessage", "First name and last name are required.");
			return "redirect:/RegimentEducation/admin";
		}
		regimentService.createChef(firstName, lastName, role, telphone, adresse, groupId, email, facebook, twitter);
		redirectAttributes.addFlashAttribute("successMessage", "Leader added.");
		return "redirect:/RegimentEducation/admin";
	}

	@PostMapping("/RegimentEducation/admin/chefs/{id}/delete")
	public String deleteChef(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
		regimentService.deleteChef(id);
		redirectAttributes.addFlashAttribute("successMessage", "Leader removed.");
		return "redirect:/RegimentEducation/admin";
	}

	private void populateCommon(Model model, String activePage) {
		model.addAttribute("regiment", regimentService.getPrimaryRegiment());
		model.addAttribute("activePage", activePage);
	}

	private static boolean isBlank(String value) {
		return value == null || value.isBlank();
	}
}
