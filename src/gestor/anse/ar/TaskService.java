package gestor.anse.ar;

import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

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
	    try (FileWriter writer = new FileWriter(filename)) {
	        for (Task t : tasks) {
	        	writer.write(t.toFileString() + "\n");
	        }
	        System.out.println("✅ Tasks saved to " + filename);
	    } catch (IOException e) {
	        System.out.println("Error saving tasks: " + e.getMessage());
	    }
	}

	public void loadTasksFromFile(String filename) {
	    tasks.clear(); // limpiar lista antes de cargar
	    try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
	        String line;
	        while ((line = reader.readLine()) != null) {
	            String[] parts = line.split(";");
	            if (parts.length == 4) {
	                String title = parts[0];
	                String description = parts[1];
	                TaskStatus status = TaskStatus.valueOf(parts[2]);
	                
	                // Parsear fecha (dd/mm/yyyy)
	                String[] dateParts = parts[3].split("/");
	                int day = Integer.parseInt(dateParts[0]);
	                int month = Integer.parseInt(dateParts[1]);
	                int year = Integer.parseInt(dateParts[2]);
	                Date date = new Date(day, month, year);

	                Task task = new Task(title, description, date);
	                task.changeStatus(status); // restaurar estado
	                tasks.add(task);
	            }
	        }
	        System.out.println("✅ Tasks loaded from " + filename);
	    } catch (IOException e) {
	        System.out.println("Error loading tasks: " + e.getMessage());
	    }
	}
	
}
