package gestor.anse.ar;

import java.util.ArrayList;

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
	
	
}
