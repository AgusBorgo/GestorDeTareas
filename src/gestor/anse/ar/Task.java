package gestor.anse.ar;

public class Task {
	
	private String title;
	private String description;
	private TaskStatus status;
	private Date date;
	
	public Task(String title, String description, Date dueDate) {
		this.date = dueDate;
		this.description = description;
		this.title = title;
		this.status = TaskStatus.INCOMPLETA;
	}

}
