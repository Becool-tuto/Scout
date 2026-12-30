package org.scout.education.regiment.internal;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.scout.education.regiment.Regiment;
import org.scout.education.regiment.SocialMedia;

@Mapper(componentModel = "spring")
public interface RegimentMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "groups", ignore = true)
	@Mapping(target = "link", ignore = true)
	void applyUpdate(@MappingTarget Regiment target, Regiment source);

	@AfterMapping
	default void updateSocialMedia(@MappingTarget Regiment target, Regiment source) {
		SocialMedia social = target.getLink();
		if (social == null) {
			social = new SocialMedia();
		}
		if (source.getLink() != null) {
			social.setEmail(source.getLink().getEmail());
			social.setFacebook(source.getLink().getFacebook());
			social.setInstagramme(source.getLink().getInstagramme());
			social.setTwitter(source.getLink().getTwitter());
			social.setGplus(source.getLink().getGplus());
		}
		target.setLink(social);
	}
}
