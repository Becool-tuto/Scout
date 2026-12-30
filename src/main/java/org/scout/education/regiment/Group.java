package org.scout.education.regiment;

import java.util.ArrayList;
import java.util.List;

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
@Table(name = "\"group\"")
public class Group {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "group_id")
	private Long id;

	@Column(name = "group_name")
	private String name;

	@Column(name = "group_desc", columnDefinition = "TEXT")
	private String description;

	@ManyToOne
	@JoinColumn(name = "group_regim")
	private Regiment regiment;

	@OneToMany(mappedBy = "group")
	private List<Chef> chefs = new ArrayList<>();

	public Group() {
	}

	public Group(String name, String description, Regiment regiment) {
		this.name = name;
		this.description = description;
		this.regiment = regiment;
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Regiment getRegiment() {
		return regiment;
	}

	public void setRegiment(Regiment regiment) {
		this.regiment = regiment;
	}

	public List<Chef> getChefs() {
		return chefs;
	}

	public void setChefs(List<Chef> chefs) {
		this.chefs = chefs;
	}
}
