package com.backoffice.projectManagement.business;

import java.util.List;

import com.backoffice.projectManagement.entity.Task;

import jakarta.ejb.Local;

@Local
public interface TaskDAO {
	List<Task> getTasks();
	void createTask(Task task);
	void updateTask(Task task);
	Task removeTask(String code);
}
