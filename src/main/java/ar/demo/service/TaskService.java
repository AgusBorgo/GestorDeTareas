package ar.demo.service;

import java.io.*;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

import ar.demo.model.Task;
import ar.demo.model.TaskStatus;
import ar.demo.util.Date;

@Service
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
    }

    // Listar tareas
    public void listTasks() {
        if (tasks.isEmpty()) {
        } else {
            for (Task t : tasks) {
                System.out.println(t);
            }
        }
    }

    public void saveTasksSerialized(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(tasks); 
        } catch (IOException e) {
            
        }
    }

    @SuppressWarnings("unchecked")
    public void loadTasksSerialized(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            tasks = (ArrayList<Task>) ois.readObject();
            listaPorFecha = new ListaOrdenadaPorFecha<>();
            for (Task t : tasks) {
                listaPorFecha.add(t); 
            }
           
        } catch (IOException | ClassNotFoundException e) {
            
        }
    }

    // Cambiar estado
    public void changeTaskStatus(String title, TaskStatus status) {
        int i = 0;
        boolean found = false;

        while (i < tasks.size() && !found) {
            Task t = tasks.get(i);
            
            if (t.sameName(title)) {
                t.changeStatus(status);
                found = true;
            }
            
            i++;
        }
    }


    // Eliminar tarea
    public void removeTask(String title) {
    	Task task = searchTask(title);
    	if (task != null) {
    	    tasks.remove(task);
    	    listaPorFecha.remove(task);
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
            }} catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

 // Devuelve la lista completa de tareas por fecha
	public void listTasksDate() {
		if (listaPorFecha.isEmpty()) {
        } else {
            for (Task t : listaPorFecha) {
            	t.toString();System.out.println(t);
            }
        }
	}
	
	// Devuelve la lista completa de tareas
	public ArrayList<Task> getTasks() {
	    return tasks;
	}

}