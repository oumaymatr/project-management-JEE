package com.backoffice.projectManagement.business.impl;

import java.util.List;

import com.backoffice.projectManagement.business.ProjectDAO;
import com.backoffice.projectManagement.business.TaskDAO;
import com.backoffice.projectManagement.entity.Task;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Stateless
public class TaskDAOImpl implements TaskDAO{

	@PersistenceContext(unitName = "projectManagementUnit")
	EntityManager em;

	@EJB
	ProjectDAO projectDao;

	@Override
	public void createTask(Task task) {
		em.persist(task);
	    projectDao.addTask(task);
	}

	@Override
	public void updateTask(Task task) {
		em.merge(task);
	}

	@Override
	public Task removeTask(String code) {
		Task task = em.find(Task.class, code);
		projectDao.removeTask(task);
		em.remove(task);
		return task;
	}
	
	@Override
	public List<Task> getTasks() {
		 String queryString = "SELECT t FROM Task t";
		 TypedQuery<Task> query = em.createQuery(queryString, Task.class);
		 List<Task> tasks = query.getResultList();
		 return tasks;
	}

}
