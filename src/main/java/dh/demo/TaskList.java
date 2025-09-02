package dh.demo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class TaskList<T extends Task> implements Iterable<T> {
    private List<T> tasks;

    public TaskList() {
        tasks = new ArrayList<>();
    }

    public void addTask(T task) {
        tasks.add(task);
    }

    public List<T> getTasks() {
        return tasks;
    }

    public List<T> filterTask(String filter) {
        List<T> filtered = tasks.stream()
                .filter(task -> task.getTitle().contains(filter))
                .collect(Collectors.toList());
        return filtered;

    }

    public List<T> sortedDueDate() {
        List<T> crunchTime = tasks.stream()
                .sorted(Comparator.comparing(Task::getDueDate))
                .collect(Collectors.toList());
        return crunchTime;
    }

    public List<T> dueToday() {
        LocalDate today = LocalDate.now();
        List<T> taskToday = tasks.stream()
                .filter(task -> today.equals(task.getDueDate()))
                .collect(Collectors.toList());
        return taskToday;
    }

    public List<T> lateDueDate() {
        LocalDate today = LocalDate.now();
        List<T> overDueDate = tasks.stream()
                .filter(task -> task.getDueDate().isBefore(today))
                .collect(Collectors.toList());
        return overDueDate;
    }

    @Override
    public Iterator<T> iterator() {
        return tasks.iterator();
    }

    public void print() {
        tasks.forEach(System.out::println);
    }
}
