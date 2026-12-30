package ar.demo.model;

import java.io.Serializable;

import ar.demo.util.Date;

public class Task implements Serializable{
	private static final long serialVersionUID = 1L;
	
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

	public void changeStatus(TaskStatus status) {
		this.status = status;
	}

	public boolean sameName(String title2) {
		return this.title.equalsIgnoreCase(title2);
	}

	@Override
	public String toString() {
	    return "Task: " + title + 
	           " | Description: " + description + 
	           " | Status: " + status + 
	           " | Due: " + date;
	}

	public String toFileString() {
		return title + ";" + description + ";" + status + ";" + date;
	}

	public TaskStatus getStatus() {
		return this.status;
	}

	public Date getDate() {
		// TODO Auto-generated method stub
		return this.date;
	}

	public String getDescription() {
		// TODO Auto-generated method stub
		return this.description;
	}

	public String getTitle() {
		// TODO Auto-generated method stub
		return this.title
				;
	}
	
	
}
