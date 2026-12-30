package org.scout.education.contact.internal;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.scout.education.contact.ContactMessage;

@Mapper(componentModel = "spring")
public interface ContactMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "name", qualifiedByName = "trim")
	@Mapping(target = "email", qualifiedByName = "trim")
	@Mapping(target = "url", qualifiedByName = "trimOrNull")
	@Mapping(target = "subject", qualifiedByName = "trimOrNull")
	@Mapping(target = "message", qualifiedByName = "trim")
	void normalize(ContactMessage source, @MappingTarget ContactMessage target);

	@Named("trim")
	default String trim(String value) {
		return value != null ? value.trim() : null;
	}

	@Named("trimOrNull")
	default String trimOrNull(String value) {
		return (value != null && !value.isBlank()) ? value.trim() : null;
	}
}
