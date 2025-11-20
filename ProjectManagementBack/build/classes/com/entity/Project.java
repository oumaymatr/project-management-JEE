package com.backoffice.projectManagement.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import jakarta.json.bind.annotation.JsonbDateFormat;
import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="project")
public class Project implements Serializable{
	 private static final long serialVersionUID = 1L;
	private String code;
	private String description;
	@JsonbDateFormat("yyyy-MM-dd")
    private LocalDate startDate;
	private List<Task> tasks;


	public Project(String code, String description, LocalDate startDate) {
		super();
		this.code = code;
		this.description = description;
		this.startDate = startDate;
	}

	public Project() {
		super();
	}

	@Id
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	@OneToMany(mappedBy="project", cascade= {CascadeType.PERSIST, CascadeType.REMOVE})
	@JsonbTransient
	public List<Task> getTasks() {
		return tasks;
	}
	public void setTasks(List<Task> tasks) {
		this.tasks = tasks;
	}

}
