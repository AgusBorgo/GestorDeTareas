package gestor.anse.ar;

import java.util.ArrayList;

public class TaskService {
	
	private ArrayList<Task> misTareas;

	public TaskService(ArrayList<Task> misTareas) {
		super();
		this.misTareas = new ArrayList<>();
	}
	
	public void agregarTarea(String title, String description, Date dueDate) {
		ValidationUtils.validateName(title);
        ValidationUtils.validateDescription(description);
        ValidationUtils.validateDate(dueDate);

        this.misTareas.add(new Task(title, description,dueDate));
	}
	
}
