package com.backoffice.projectManagement.business;

import java.util.List;

import com.backoffice.projectManagement.entity.Project;
import com.backoffice.projectManagement.entity.Task;

import jakarta.ejb.Local;

@Local
public interface ProjectDAO {
	void createProject(Project project);
	void updateProject(Project project);
	Project removeProject(String code);
	void addTask(Task task);
	void removeTask(Task task);
	List<Project> getProjects();
	Project getProject(String code);
}
