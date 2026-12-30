package org.scout.education.regiment;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "regiment")
public class Regiment {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "regim_id")
	private Long id;

	@Column(name = "regim_name")
	private String name;

	@Column(name = "regim_adr")
	private String adresse;

	@Column(name = "regim_phone")
	private String telphone;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "regim_link")
	private SocialMedia link;

	@Column(name = "regim_whoweare", columnDefinition = "TEXT")
	private String whoweare;

	@OneToMany(mappedBy = "regiment")
	private List<Group> groups = new ArrayList<>();

	public Regiment() {
	}

	public Regiment(String name, String adresse, String telphone, SocialMedia link, String whoweare) {
		this.name = name;
		this.adresse = adresse;
		this.telphone = telphone;
		this.link = link;
		this.whoweare = whoweare;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public SocialMedia getLink() {
		return link;
	}

	public void setLink(SocialMedia link) {
		this.link = link;
	}

	public String getWhoweare() {
		return whoweare;
	}

	public void setWhoweare(String whoweare) {
		this.whoweare = whoweare;
	}

	public List<Group> getGroups() {
		return groups;
	}

	public void setGroups(List<Group> groups) {
		this.groups = groups;
	}
}
