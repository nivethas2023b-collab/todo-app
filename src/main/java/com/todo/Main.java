package com.todo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        TaskService service = new TaskService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add 2.View 3.Update 4.Delete 5.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Description: ");
                    String desc = sc.nextLine();

                    System.out.println(service.addTask(title, desc));
                    break;

                case 2:
                    service.getAllTasks().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Title: ");
                    String t = sc.nextLine();

                    System.out.print("New Desc: ");
                    String d = sc.nextLine();

                    System.out.print("Completed (true/false): ");
                    boolean c = sc.nextBoolean();

                    System.out.println(service.updateTask(id, t, d, c));
                    break;

                case 4:
                    System.out.print("ID: ");
                    int delId = sc.nextInt();
                    service.deleteTask(delId);
                    System.out.println("Deleted!");
                    break;

                case 5:
                    return;
            }
        }
    }
}