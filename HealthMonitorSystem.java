import java.io.*;
import java.util.*;

// Abstract base class (Abstraction)
abstract class Sensor {
    protected String sensorName;

    public Sensor(String name) {
        this.sensorName = name;
    }

    // Abstract method (Polymorphism)
    public abstract double readValue();
}
// Heart Rate Sensor (Inheritance)
class HeartRateSensor extends Sensor {
    private Random random = new Random();
    public HeartRateSensor() {
        super("Heart Rate Sensor");
    }
    @Override
    public double readValue() {
        return 60 + random.nextInt(40); // Simulate 60–100 bpm
    }
}
// Temperature Sensor (Inheritance)
class TemperatureSensor extends Sensor {
    private Random random = new Random();

    public TemperatureSensor() {
        super("Temperature Sensor");
    }
    @Override
    public double readValue() {
        return 36 + random.nextDouble() * 2; // Simulate 36–38 °C
    }
}
// Patient Class (Encapsulation)
class Patient {
    private String id;
    private String name;
    private int age;
    private double heartRate;
    private double temperature;
    public Patient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    public void updateReadings(double heartRate, double temperature) {
        this.heartRate = heartRate;
        this.temperature = temperature;
    }
    public String getStatus() {
        if (heartRate > 100 || temperature > 37.5)
            return "Warning: Abnormal";
        else
            return "Normal";
    }
    @Override
    public String toString() {
        return id + "," + name + "," + age + "," + heartRate + "," + temperature + "," + getStatus();
    }
}
public class HealthMonitorSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Patient> patients = new ArrayList<>();
        HeartRateSensor hrSensor = new HeartRateSensor();
        TemperatureSensor tempSensor = new TemperatureSensor();
        System.out.println("=== HEALTH MONITOR SYSTEM ===");
        try {
            System.out.print("Enter number of patients: ");
            int n = sc.nextInt();
            sc.nextLine();
            for (int i = 0; i < n; i++) {
                System.out.print("\nEnter Patient ID: ");
                String id = sc.nextLine();
                System.out.print("Enter Patient Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();
                Patient p = new Patient(id, name, age);
                // Generate simulated readings (Loops + Operators)
                double heartRate = hrSensor.readValue();
                double temperature = tempSensor.readValue();
                p.updateReadings(heartRate, temperature);
                patients.add(p);
            }
            // Save to file (File Handling)
            saveData(patients);
            // Display Results
            System.out.println("\n--- Patient Health Summary ---");
            for (Patient p : patients) {
                System.out.println(p.toString());
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input type. Please enter correct data.");
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
    // Method to save data into a file
    public static void saveData(List<Patient> patients) {
        try (FileWriter fw = new FileWriter("patients_data.txt", true)) {
            fw.write("ID,Name,Age,HeartRate,Temperature,Status\n");
            for (Patient p : patients) {
                fw.write(p.toString() + "\n");
            }
            System.out.println("\nData saved to patients_data.txt successfully!");
        } catch (IOException e) {
            System.out.println("File Write Error: " + e.getMessage());
        }
    }
}