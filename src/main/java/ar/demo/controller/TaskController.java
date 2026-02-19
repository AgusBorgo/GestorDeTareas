package ar.demo.controller;

import java.util.Scanner;

import ar.demo.model.TaskStatus;
import ar.demo.service.TaskService;
import ar.demo.util.Date;

public class TaskController {
    private TaskService service;
    private Scanner scanner;

    public TaskController(TaskService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void show() {
        int option = -1;
        while (option != 0) {
            printMenu();
            option = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer
            handleOption(option);
        }
        System.out.println("Exiting program...");
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n=== Task Manager Menu ===");
        System.out.println("1. Add Task");
        System.out.println("2. List Tasks");
        System.out.println("3. Change Task Status");
        System.out.println("4. Remove Task");
        System.out.println("5. Save Tasks");
        System.out.println("6. Load Tasks");
        System.out.println("7. List Tasks date");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private void handleOption(int option) {
        if (option == 1) addTask();
        else if (option == 2) service.listTasks();
        else if (option == 3) changeStatus();
        else if (option == 4) removeTask();
        else if (option == 5) saveTasks();
        else if (option == 6) loadTasks();
        else if (option == 7) service.listTasksDate();
        else if (option != 0) System.out.println("Invalid option.");
    }

    private void addTask() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        while (title.trim().isEmpty()) {
            System.out.println("❌ Title cannot be empty. Please try again.");
            System.out.print("Enter title: ");
            title = scanner.nextLine();
        }

        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        while (description.trim().isEmpty()) {
            System.out.println("❌ Description cannot be empty. Please try again.");
            System.out.print("Enter description: ");
            description = scanner.nextLine();
        }

        int day = -1;
        while (day < 1 || day > 31) {
            System.out.print("Enter day (1-31): ");
            if (scanner.hasNextInt()) {
                day = scanner.nextInt();
            } else {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.next(); // limpiar entrada inválida
            }
        }

        int month = -1;
        while (month < 1 || month > 12) {
            System.out.print("Enter month (1-12): ");
            if (scanner.hasNextInt()) {
                month = scanner.nextInt();
            } else {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.next();
            }
        }

        int year = -1;
        while (year < 2026 || year > 2100) {
            System.out.print("Enter year (2026-2100): ");
            if (scanner.hasNextInt()) {
                year = scanner.nextInt();
            } else {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.next();
            }
        }

        scanner.nextLine(); // limpiar buffer
        Date date = new Date(day, month, year);
        service.addTask(title, description, date);
    }

    private void changeStatus() {
        System.out.print("Enter task title to change status: ");
        String taskTitle = scanner.nextLine();
        System.out.print("Enter new status (INCOMPLETA, PENDIENTE, COMPLETA): ");
        String statusStr = scanner.nextLine();
        try {
            TaskStatus status = TaskStatus.valueOf(statusStr.toUpperCase());
            service.changeTaskStatus(taskTitle, status);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status.");
        }
    }

    private void removeTask() {
        System.out.print("Enter task title to remove: ");
        String removeTitle = scanner.nextLine();
        service.removeTask(removeTitle);
    }

    private void saveTasks() {
        service.saveTasksSerialized("tasks.ser");
        service.saveTasksCSV("tasks.csv");
    }

    private void loadTasks() {
        service.loadTasksSerialized("tasks.ser");
    }
}