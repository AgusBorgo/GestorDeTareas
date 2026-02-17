package gestor.anse.ar;

public class Main {
    public static void main(String[] args) {
        // Crear servicio de tareas
        TaskService service = new TaskService();

        // Crear fechas
        Date date1 = new Date(20, 2, 2026);
        Date date2 = new Date(25, 2, 2026);

        // Agregar tareas
        service.addTask("Java Project", "Finish MVP", date1);
        service.addTask("Study .NET", "Review clean architecture", date2);

        // Mostrar todas las tareas
        System.out.println("\n--- Listing tasks ---");
        service.listTasks();

        // Cambiar estado de una tarea
        System.out.println("\n--- Changing task status ---");
        service.changeTaskStatus("Java Project", TaskStatus.COMPLETA);

        // Mostrar nuevamente las tareas
        System.out.println("\n--- Listing tasks after status change ---");
        service.listTasks();

        // Eliminar una tarea
        System.out.println("\n--- Removing a task ---");
        service.removeTask("Study .NET");

        // Mostrar lista final
        System.out.println("\n--- Final task list ---");
        service.listTasks();

        // Intentar eliminar una tarea inexistente
        System.out.println("\n--- Trying to remove non-existing task ---");
        service.removeTask("NonExistingTask");
        
        
        
        System.out.println("\n--- Saving task ---");
     // Guardar en archivo
        service.saveTasksToFile("tasks.txt");

        // Limpiar lista y cargar desde archivo
        service.loadTasksFromFile("tasks.txt");

     // Mostrar tareas cargadas
        System.out.println("\n--- Tasks after loading ---");
        service.listTasks();

    }
}