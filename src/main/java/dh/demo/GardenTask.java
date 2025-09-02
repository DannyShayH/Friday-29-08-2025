package dh.demo;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class GardenTask extends Task {
    private String gardenLocation;


    public GardenTask(String title, String description, LocalDate dueDate, String gardenLocation) {
        super(title, description, dueDate);
        this.gardenLocation = gardenLocation;
    }

    @Override
    public String toString() {
        return "Garden Task: " + getTitle() + "\nDue: " + getDueDate() + "\nDescription: " + getDescription() +
                "\nGarden Location: " + getGardenLocation() + "\n~~~~~~~~~~~~~~~~~~";
    }
}