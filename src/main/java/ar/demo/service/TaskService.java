package ar.demo.service;

import java.io.*;
import java.util.ArrayList;

import ar.demo.model.Task;
import ar.demo.model.TaskStatus;
import ar.demo.util.Date;

public class TaskService {
    private ArrayList<Task> tasks;
    private ListaOrdenadaPorFecha<Task> listaPorFecha;
    

    public TaskService() {
		super();
		this.tasks = new ArrayList<>();
		this.listaPorFecha = new ListaOrdenadaPorFecha<>();
	}

	// Agregar tarea
    public void addTask(String title, String description, Date date) {
        Task t = new Task(title, description, date);
        tasks.add(t);
        listaPorFecha.add(t);
        System.out.println("✅ Task added: " + title);
    }

    // Listar tareas
    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            for (Task t : tasks) {
                System.out.println(t);
            }
        }
    }

    public void saveTasksSerialized(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(tasks); // solo guardamos la lista principal
            System.out.println("✅ Tasks saved to " + filename + " (serialized)");
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadTasksSerialized(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            tasks = (ArrayList<Task>) ois.readObject();
            listaPorFecha = new ListaOrdenadaPorFecha<>();
            for (Task t : tasks) {
                listaPorFecha.add(t); // reconstruimos la lista ordenada
            }
            System.out.println("✅ Tasks loaded from " + filename + " (serialized)");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }

    // Cambiar estado
    public void changeTaskStatus(String title, TaskStatus status) {
        for (Task t : tasks) {
            if (t.sameName(title)) {
                t.changeStatus(status);
                return;
            }
        }
        System.out.println("Task not found: " + title);
    }

    // Eliminar tarea
    public void removeTask(String title) {
    	int i = 0;
    	boolean removed = false;
    	if(searchTask(title) != null && i < tasks.size()) {
    		this.tasks.remove(i);
    		this.listaPorFecha.remove(searchTask(title));
    		removed = true;
    	} else {
    		i++;
    	}
        
        if(removed) {

            System.out.println("Task removed: " + title);
        } else { 
        	System.out.println("Task not find: " + title);
        }
    }
    
    private Task searchTask(String title) {
        int i = 0;
        Task found = null;

        // Mientras no lleguemos al final y no hayamos encontrado
        while (i < tasks.size() && found == null) {
            Task current = tasks.get(i);
            if (current.sameName(title)) {
                found = current; // lo encontramos
            }
            i++;
        }

        return found; // devuelve la tarea encontrada o null si no existe
    }

	// Guardar en CSV
    public void saveTasksCSV(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            // Cabecera
            writer.write("Title,Description,Status,Date\n");

            // Cada tarea en una fila
            for (Task t : tasks) {
                writer.write(t.toFileString().replace(";", ",") + "\n");
            }
            System.out.println("✅ Tasks saved to " + filename + " (CSV)");
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

	public void listTasksDate() {
		if (listaPorFecha.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            for (Task t : listaPorFecha) {
                System.out.println(t);
            }
        }
	}

}