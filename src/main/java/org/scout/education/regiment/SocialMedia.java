package org.scout.education.regiment;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "social_media")
public class SocialMedia {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "social_id")
	private Long id;

	@Column(name = "social_mail")
	private String email;

	@Column(name = "social_face")
	private String facebook;

	@Column(name = "social_insta")
	private String instagramme;

	@Column(name = "social_gplus")
	private String gplus;

	@Column(name = "social_twit")
	private String twitter;

	public SocialMedia() {
	}

	public SocialMedia(String email, String facebook, String instagramme, String gplus, String twitter) {
		this.email = email;
		this.facebook = facebook;
		this.instagramme = instagramme;
		this.gplus = gplus;
		this.twitter = twitter;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFacebook() {
		return facebook;
	}

	public void setFacebook(String facebook) {
		this.facebook = facebook;
	}

	public String getInstagramme() {
		return instagramme;
	}

	public void setInstagramme(String instagramme) {
		this.instagramme = instagramme;
	}

	public String getGplus() {
		return gplus;
	}

	public void setGplus(String gplus) {
		this.gplus = gplus;
	}

	public String getTwitter() {
		return twitter;
	}

	public void setTwitter(String twitter) {
		this.twitter = twitter;
	}
}
