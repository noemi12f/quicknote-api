package com.example.quicknote_api.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.example.quicknote_api.model.Task;
import com.example.quicknote_api.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Listar todas las tareas
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Buscar tarea por ID

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                    new NoSuchElementException(
                        "No se encontró la tarea con ID " + id));
    }

    // Crear tarea
    public Task createTask(Task task) {

        Task newTask = new Task();

        newTask.setTitle(task.getTitle());
        newTask.setDescription(task.getDescription());
        newTask.setCompleted(task.isCompleted());

        return taskRepository.save(newTask);
    }

    // Actualizar tarea
    public Task updateTask(Long id, Task task) {

        Task existingTask = getTaskById(id);

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setCompleted(task.isCompleted());

        return taskRepository.save(existingTask);
    }

    // Eliminar tarea
    public void deleteTask(Long id) {

        Task task = getTaskById(id);
        taskRepository.delete(task);
    }
}