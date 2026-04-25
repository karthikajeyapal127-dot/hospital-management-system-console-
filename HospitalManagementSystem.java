import java.util.*;
import java.io.*;
class Person {
    protected int id;
    protected String name;
    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public void showDetails() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}
class Patient extends Person {
    private int age;
    private String disease;
    public Patient(int id, String name, int age, String disease) {
        super(id, name);
        this.age = age;
        this.disease = disease;
    }
    public int getId() {
        return id;
    }
    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Age: " + age + ", Disease: " + disease);
    }
}
class Doctor extends Person {
    private String specialization;
    private String availableTime;
    public Doctor(int id, String name, String specialization, String availableTime) {
        super(id, name);
        this.specialization = specialization;
        this.availableTime = availableTime;
    }
    public int getId() {
        return id;
    }
    public String getAvailableTime() {
        return availableTime;
    }
    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Specialization: " + specialization +
                ", Available Time: " + availableTime);
    }
}
class Appointment {
    int patientId;
    int doctorId;
    public Appointment(int patientId, int doctorId) {
        this.patientId = patientId;
        this.doctorId = doctorId;
    }
    public void showAppointment() {
        System.out.println("Patient ID: " + patientId + ", Doctor ID: " + doctorId);
    }
}
class FileHandler {
    public void writeData(String data) {
        try {
            FileWriter fw = new FileWriter("hospital.txt");
            fw.write(data);
            fw.close();
            System.out.println("Data saved to file.");
        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }
    public void readData() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("hospital.txt"));
            String line;
            System.out.println("\\n--- File Data ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}
public class HospitalManagementSystem {
    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static FileHandler fileHandler = new FileHandler();
    public static void addPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();
        patients.add(new Patient(id, name, age, disease));
        System.out.println("Patient added successfully!");
    }
    public static void viewPatients() {
        System.out.println("\\n--- Patient List ---");
        for (Patient p : patients) {
            p.showDetails();
            System.out.println();
        }
    }
    public static void addDoctor() {
        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Specialization: ");
        String spec = sc.nextLine();
        System.out.print("Enter Available Time: ");
        String time = sc.nextLine();
        doctors.add(new Doctor(id, name, spec, time));
        System.out.println("Doctor added successfully!");
    }
     public static void viewDoctors() {
        System.out.println("\\n--- Doctor List ---");
        for (Doctor d : doctors) {
            d.showDetails();
            System.out.println();
        }
    }
    public static void bookAppointment() {
        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt();
        System.out.print("Enter Doctor ID: ");
        int did = sc.nextInt();
        appointments.add(new Appointment(pid, did));
        System.out.println("Appointment booked!");
    }
    public static void viewAppointments() {
        System.out.println("\\n--- Appointments ---");
        for (Appointment a : appointments) {
            a.showAppointment();
        }
    }
    public static void saveToFile() {
        StringBuilder data = new StringBuilder();
        for (Patient p : patients) {
            data.append("Patient: ").append(p.getId()).append("\\n");
        }
        fileHandler.writeData(data.toString());
    }
    public static void menu() {
        int choice;
        do {
            System.out.println("\\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Add Doctor");
            System.out.println("4. View Doctors");
            System.out.println("5. Book Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Save to File");
            System.out.println("8. Read from File");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1: addPatient(); break;
                case 2: viewPatients(); break;
                case 3: addDoctor(); break;
                case 4: viewDoctors(); break;
                case 5: bookAppointment(); break;
                case 6: viewAppointments(); break;
                case 7: saveToFile(); break;
                case 8: fileHandler.readData(); break;
                case 9: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 9);
    }
    public static void main(String[] args) {
        menu();
    }
}