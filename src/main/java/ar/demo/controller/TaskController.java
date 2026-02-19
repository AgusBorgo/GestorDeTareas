package ar.demo.controller;

import ar.demo.model.Task;
import ar.demo.model.TaskStatus;
import ar.demo.service.TaskService;
import ar.demo.util.Date;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public List<Task> listTasks() {
        return service.getTasks();
    }
    
    // Agregar una tarea
    @PostMapping
    public List<Task> addTask(@RequestBody Task task) {
        service.addTask(task.getTitle(), task.getDescription(), task.getDate());
        return service.getTasks();
    }


    @PutMapping("/{title}/status")
    public String changeStatus(@PathVariable String title,
                               @RequestParam String status) {
        try {
            TaskStatus taskStatus = TaskStatus.valueOf(status.toUpperCase());
            service.changeTaskStatus(title, taskStatus);
            return "✅ Status updated!";
        } catch (IllegalArgumentException e) {
            return "❌ Invalid status.";
        }
    }


 // Eliminar tarea
    @DeleteMapping("/{title}")
    public String removeTask(@PathVariable String title) {
        service.removeTask(title);
        return "✅ Task removed!";
    }


 // Guardar tareas en archivos
    @PostMapping("/save")
    public String saveTasks() {
        service.saveTasksSerialized("tasks.ser");
        service.saveTasksCSV("tasks.csv");
        return "✅ Tasks saved successfully!";
    }

    // Cargar tareas desde archivo
    @PostMapping("/load")
    public String loadTasks() {
        service.loadTasksSerialized("tasks.ser");
        return "✅ Tasks loaded successfully!";
    }
}