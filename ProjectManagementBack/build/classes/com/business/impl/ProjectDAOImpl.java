package com.backoffice.projectManagement.business.impl;

import java.util.List;

import com.backoffice.projectManagement.business.ProjectDAO;
import com.backoffice.projectManagement.entity.Project;
import com.backoffice.projectManagement.entity.Task;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Stateless
public class ProjectDAOImpl implements ProjectDAO{

	@PersistenceContext(unitName = "projectManagementUnit")
	EntityManager em;

	@Override
	public void createProject(Project project) {
		em.persist(project);
	}

	@Override
	public void updateProject(Project project) {
		em.merge(project);
	}

	@Override
	public Project removeProject(String code) {
		Project project = em.find(Project.class, code);
		em.remove(project);
		return project;
	}

	@Override
	public void addTask(Task task) {
		Project project = em.find(Project.class, task.getProject().getCode());
	    project.getTasks().add(task);
	    em.merge(project);
	}

	@Override
	public void removeTask(Task task) {
	    Project project = em.find(Project.class, task.getProject().getCode());
	    project.getTasks().remove(task);
	    em.merge(project);
	}
	
	@Override
	public List<Project> getProjects() {
		 String queryString = "SELECT p FROM Project p";
		 TypedQuery<Project> query = em.createQuery(queryString, Project.class);
		 return query.getResultList();
	}
	
	@Override
	public Project getProject(String code) {
		 String queryString = "SELECT p FROM Project p WHERE p.code = :code";
		 TypedQuery<Project> query = em.createQuery(queryString, Project.class);
		 query.setParameter("code", code);
		 return query.getSingleResult();
	}

}
