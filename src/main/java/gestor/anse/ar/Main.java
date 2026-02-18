package gestor.anse.ar;

public class Main {
    public static void main(String[] args) {
        TaskService service = new TaskService();
        Menu menu = new Menu(service);
        menu.show(); 
    }
}