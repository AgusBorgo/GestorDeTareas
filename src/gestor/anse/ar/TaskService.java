package gestor.anse.ar;

import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TaskService {
	
	private ArrayList<Task> tasks;

	public TaskService() {
		super();
		this.tasks = new ArrayList<>();
	}
	
	public void addTask(String title, String description, Date dueDate) {
		ValidationUtils.validateName(title);
        ValidationUtils.validateDescription(description);
        ValidationUtils.validateDate(dueDate);

        this.tasks.add(new Task(title, description,dueDate));
	}
	
	public void changeTaskStatus(String title, TaskStatus status) {
		Task foundTask = searchTask(title);
		if(foundTask != null) {
			foundTask.changeStatus(status);
		} else {
			System.out.println("The task doesnt exists");
		}
	}
	
	public void removeTask(String title) {
		Task foundTask = searchTask(title);
		if(foundTask != null) {
			this.tasks.remove(foundTask);
			System.out.println("Task: " + title + " deleted.");
		} else {
			System.out.println("The task doesnt exists");
		}
	}
	
	private Task searchTask(String title) {
		Task foundTask = null;
		int i = 0;
		
		while(foundTask == null && i < this.tasks.size()) {
			if (tasks.get(i).sameName(title)) {
				foundTask = tasks.get(i);
			} else {
				i++;
			}
		}
		return foundTask;
	}
	
	public void listTasks() {
	    if (tasks.isEmpty()) {
	        System.out.println("No tasks available.");
	    } else {
	        System.out.println("\n=== Task List ===");
	        for (Task t : tasks) {
	            System.out.println(t);
	        }
	    }
	}
	
	public void saveTasksToFile(String filename) {
	    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
	        oos.writeObject(tasks); // guarda la lista completa
	        System.out.println("✅ Tasks saved to " + filename + " (serialized)");
	    } catch (IOException e) {
	        System.out.println("Error saving tasks: " + e.getMessage());
	    }
	}
	
	@SuppressWarnings("unchecked")
	public void loadTasksFromFile(String filename) {
	    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
	        tasks = (ArrayList<Task>) ois.readObject(); // reconstruye la lista completa
	        System.out.println("✅ Tasks loaded from " + filename + " (serialized)");
	    } catch (IOException | ClassNotFoundException e) {
	        System.out.println("Error loading tasks: " + e.getMessage());
	    }
	}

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

	
}
