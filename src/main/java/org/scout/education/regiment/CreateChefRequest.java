package org.scout.education.regiment;

public record CreateChefRequest(
		String firstName,
		String lastName,
		String role,
		String telphone,
		String adresse,
		Long groupId,
		String email,
		String facebook,
		String twitter) {
}
