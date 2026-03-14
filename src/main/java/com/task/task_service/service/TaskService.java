package com.task.task_service.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.task.task_service.client.ProjectServiceClient;
import com.task.task_service.client.UserServiceClient;
import com.task.task_service.dto.AssignTaskDTO;
import com.task.task_service.dto.CommentDTO;
import com.task.task_service.dto.StatusDTO;
import com.task.task_service.dto.TaskDTO;
import com.task.task_service.exception.TaskNotFoundException;
import com.task.task_service.model.Comment;
import com.task.task_service.model.Task;
import com.task.task_service.repository.TaskRepository;

@Service
public class TaskService {

	@Autowired
	private TaskRepository repository;

	@Autowired
	private ProjectServiceClient projectClient;

	@Autowired
	private UserServiceClient userClient;

	public TaskDTO createTask(TaskDTO dto) {

		boolean projectExists = projectClient.projectExists(dto.getProjectId());

		if (!projectExists) {
			throw new RuntimeException("Project does not exist");
		}

		Task task = new Task();

		task.setProjectId(dto.getProjectId());
		task.setTitle(dto.getTitle());
		task.setDescription(dto.getDescription());
		task.setPriority(dto.getPriority());
		task.setDueDate(dto.getDueDate());
		task.setAssignedTo(dto.getAssignedTo());
		task.setStatus("TODO");
		task.setCreatedAt(LocalDateTime.now());

		Task saved = repository.save(task);

		return mapToDTO(saved);
	}

	// GET TASK BY ID
	public TaskDTO getTaskById(String id) {

		Task task = repository.findById(id)
				.orElseThrow(() -> new TaskNotFoundException("Task not found with id " + id));

		return mapToDTO(task);
	}

	// GET TASKS BY PROJECT
	public List<TaskDTO> getTasksByProject(String projectId) {

		return repository.findByProjectId(projectId).stream().map(this::mapToDTO).collect(Collectors.toList());
	}

	// UPDATE TASK
	public TaskDTO updateTask(String id, TaskDTO dto) {

		Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found"));

		task.setTitle(dto.getTitle());
		task.setDescription(dto.getDescription());
		task.setPriority(dto.getPriority());
		task.setDueDate(dto.getDueDate());

		Task updated = repository.save(task);

		return mapToDTO(updated);
	}

	// DELETE TASK
	public void deleteTask(String id) {

		Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found"));

		repository.delete(task);
	}

	public TaskDTO assignTask(String id, AssignTaskDTO dto) {

		Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found"));

		boolean userExists = userClient.userExists(dto.getUserId());

		if (!userExists) {
			throw new RuntimeException("User does not exist");
		}

		task.setAssignedTo(dto.getUserId());

		Task updated = repository.save(task);

		return mapToDTO(updated);
	}

	// UPDATE STATUS
	public TaskDTO updateStatus(String id, StatusDTO dto) {

		Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found"));

		task.setStatus(dto.getStatus());

		Task updated = repository.save(task);

		return mapToDTO(updated);
	}

	// ADD COMMENT
	public TaskDTO addComment(String id, CommentDTO dto) {

		Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found"));

		Comment comment = new Comment();
		comment.setUserId(dto.getUserId());
		comment.setMessage(dto.getMessage());
		comment.setCreatedAt(LocalDateTime.now());

		task.getComments().add(comment);

		Task updated = repository.save(task);

		return mapToDTO(updated);
	}

	// MAPPER
	public TaskDTO mapToDTO(Task task) {
	    TaskDTO dto = new TaskDTO();
	    dto.setId(task.getId());
	    dto.setProjectId(task.getProjectId());
	    dto.setTitle(task.getTitle());
	    dto.setDescription(task.getDescription());
	    dto.setPriority(task.getPriority());
	    dto.setDueDate(task.getDueDate());
	    dto.setAssignedTo(task.getAssignedTo());
	    dto.setStatus(task.getStatus());
	    dto.setCreatedAt(task.getCreatedAt());
	    // ensure comments is never null
	    dto.setComments(new ArrayList()); 
	    return dto;
	}
}