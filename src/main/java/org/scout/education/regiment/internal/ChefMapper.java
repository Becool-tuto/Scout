package org.scout.education.regiment.internal;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.scout.education.regiment.Chef;
import org.scout.education.regiment.CreateChefRequest;
import org.scout.education.regiment.Group;
import org.scout.education.regiment.SocialMedia;

@Mapper(componentModel = "spring")
public interface ChefMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "firstName", source = "request.firstName", qualifiedByName = "trim")
	@Mapping(target = "lastName", source = "request.lastName", qualifiedByName = "trim")
	@Mapping(target = "role", source = "request.role", qualifiedByName = "trimOrNull")
	@Mapping(target = "adresse", source = "request.adresse", qualifiedByName = "trimOrNull")
	@Mapping(target = "telphone", source = "request.telphone", qualifiedByName = "trimOrNull")
	@Mapping(target = "link", expression = "java(toSocialMedia(request))")
	@Mapping(target = "group", source = "group")
	Chef toEntity(CreateChefRequest request, Group group);

	default SocialMedia toSocialMedia(CreateChefRequest request) {
		String email = trimOrNull(request.email());
		String facebook = trimOrNull(request.facebook());
		String twitter = trimOrNull(request.twitter());
		if (email == null && facebook == null && twitter == null) {
			return null;
		}
		return new SocialMedia(email, facebook, null, null, twitter);
	}

	@Named("trim")
	default String trim(String value) {
		return value != null ? value.trim() : null;
	}

	@Named("trimOrNull")
	default String trimOrNull(String value) {
		return (value != null && !value.isBlank()) ? value.trim() : null;
	}
}
