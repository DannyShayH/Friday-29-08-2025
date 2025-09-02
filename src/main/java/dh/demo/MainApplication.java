package dh.demo;

import java.time.LocalDate;
import java.util.List;

public class MainApplication {
    public static void main(String[] args) {

        TaskList<Task> taskList = new TaskList<>();

        taskList.addTask(new Task("Trash Duty","Remember to take out trash",
                         LocalDate.now().plusDays(3)));
        taskList.addTask(new Task("Bills","Remember to pay rent",
                         LocalDate.now()));
        taskList.addTask(new Task("Cat Duty", "Remember to feed the cat",
                         LocalDate.now().minusDays(2)));
        taskList.addTask(new GardenTask("Water Plants", "Remember to water plants 1 liter",
                         LocalDate.now().plusDays(5),"Bedroom window"));
        taskList.addTask(new GardenTask("Trim The Bush", "Remember to trim the bush 1 centimeter",
                         LocalDate.now().minusDays(10),"Backyard"));
        taskList.addTask(new GardenTask("Remove Weeds", "Remember to remove all weeds",
                         LocalDate.now().minusDays(10),"Driveway"));

        System.out.println("    All Tasks\n~~~~~~~~~~~~~~~~~~");
        taskList.print();

        System.out.println();

        System.out.println("Sorted By Due Date\n~~~~~~~~~~~~~~~~~~");
        List<Task> sortedTasks = taskList.sortedDueDate();
        sortedTasks.forEach(System.out::println);

        System.out.println();

        System.out.println("    Tasks Due\n~~~~~~~~~~~~~~~~~~");
        List<Task> dueToday = taskList.dueToday();
        dueToday.forEach(System.out::println);

        System.out.println();

        System.out.println("  Tasks OverDue\n~~~~~~~~~~~~~~~~~~");
        List<Task> overDue = taskList.lateDueDate();
        overDue.forEach(System.out::println);

        System.out.println();

        System.out.println("Task with filter\n~~~~~~~~~~~~~~~~~~");
        List<Task> filteredTask = taskList.filterTask("Cat");
        filteredTask.forEach(System.out::println);

        System.out.println();

        System.out.println("Don't know why I have it but it works\n~~~~~~~~~~~~~~~~~~");
        List<Task> getTasks = taskList.getTasks();
        getTasks.forEach(System.out::println);
    }
}