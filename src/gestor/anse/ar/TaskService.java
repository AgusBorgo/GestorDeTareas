package gestor.anse.ar;

import java.io.*;
import java.util.ArrayList;

public class TaskService {
    private ArrayList<Task> tasks = new ArrayList<>();

    // Agregar tarea
    public void addTask(String title, String description, Date date) {
        Task t = new Task(title, description, date);
        tasks.add(t);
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

    // Guardar con serialización
    public void saveTasksSerialized(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(tasks); // guarda la lista completa
            System.out.println("✅ Tasks saved to " + filename + " (serialized)");
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    // Cargar con serialización
    @SuppressWarnings("unchecked")
    public void loadTasksSerialized(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            tasks = (ArrayList<Task>) ois.readObject(); // casteo necesario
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
        tasks.removeIf(t -> t.sameName(title));
        System.out.println("Task removed: " + title);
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

}