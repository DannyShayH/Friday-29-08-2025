package dh.demo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Task {
    private String title;
    private String description;
    private LocalDate dueDate;

    @Override
    public String toString() {
        return "Task: " + title +
                "\nDescription: " + description +
                "\nDue: " + dueDate + "\n~~~~~~~~~~~~~~~~~~";
    }
}
