package org.scout.education.regiment;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "chef")
public class Chef {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "chef_id")
	private Long id;

	@Column(name = "chef_fname")
	private String firstName;

	@Column(name = "chef_lname")
	private String lastName;

	@Column(name = "chef_role")
	private String role;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "chef_link")
	private SocialMedia link;

	@Column(name = "chef_adr")
	private String adresse;

	@Column(name = "chef_phone")
	private String telphone;

	@ManyToOne
	@JoinColumn(name = "chef_group")
	private Group group;

	public Chef() {
	}

	public Chef(String firstName, String lastName, String role, SocialMedia link, String adresse, String telphone, Group group) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.role = role;
		this.link = link;
		this.adresse = adresse;
		this.telphone = telphone;
		this.group = group;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public SocialMedia getLink() {
		return link;
	}

	public void setLink(SocialMedia link) {
		this.link = link;
	}

	public String getAdresse() {
		return adresse;
	}

	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	public String getTelphone() {
		return telphone;
	}

	public void setTelphone(String telphone) {
		this.telphone = telphone;
	}

	public Group getGroup() {
		return group;
	}

	public void setGroup(Group group) {
		this.group = group;
	}

	public String getFullName() {
		String fn = firstName != null ? firstName.trim() : "";
		String ln = lastName != null ? lastName.trim() : "";
		return (fn + " " + ln).trim();
	}
}
