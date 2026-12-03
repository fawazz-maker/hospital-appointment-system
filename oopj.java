import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class User {
    private final String id;
    private final String username;
    private final String password;

    public User(String id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}

class Appointment {
    private final String patientId;
    private final String doctorId;
    private final String date;

    public Appointment(String patientId, String doctorId, String date) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
    }

    @Override
    public String toString() {
        return "Patient ID: " + patientId + " | Doctor ID: " + doctorId + " | Date: " + date;
    }
}

abstract class Person {
    private String id;
    private String name;
    private String contactNumber;
    private int age;

    protected Person(String id, String name, String contactNumber, int age) {
        this.id = id;
        this.name = name;
        this.contactNumber = contactNumber;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Age: " + age);
    }
}

class Patient extends Person {
    public Patient(String id, String name, String contactNumber, int age) {
        super(id, name, contactNumber, age);
    }
}

class Doctor extends Person {
    private final String specialization;

    public Doctor(String id, String name, String contactNumber, int age, String specialization) {
        super(id, name, contactNumber, age);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Specialization: " + specialization);
    }
}

class InputHelper {
    public static String readNonEmpty(Scanner scanner, String prompt) {
        System.out.println(prompt);
        String value = scanner.nextLine().trim();
        while (value.isEmpty()) {
            System.out.println("Input cannot be empty. " + prompt);
            value = scanner.nextLine().trim();
        }
        return value;
    }

    public static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            String raw = scanner.nextLine().trim();
            try {
                int parsed = Integer.parseInt(raw);
                if (parsed > 0) {
                    return parsed;
                }
                System.out.println("Please enter a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

class ClinicService {
    private final List<Patient> patients = new ArrayList<>();
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();

    public void addPatient(Scanner scanner) {
        String id = InputHelper.readNonEmpty(scanner, "Enter Patient's ID:");
        if (findPatientById(id) != null) {
            System.out.println("A patient with this ID already exists.");
            return;
        }
        String name = InputHelper.readNonEmpty(scanner, "Enter Patient's Name:");
        String contact = InputHelper.readNonEmpty(scanner, "Enter Patient's Contact Number:");
        int age = InputHelper.readPositiveInt(scanner, "Enter Patient's Age:");

        patients.add(new Patient(id, name, contact, age));
        System.out.println("Patient added successfully.");
    }

    public void addDoctor(Scanner scanner) {
        String id = InputHelper.readNonEmpty(scanner, "Enter Doctor's ID:");
        if (findDoctorById(id) != null) {
            System.out.println("A doctor with this ID already exists.");
            return;
        }
        String name = InputHelper.readNonEmpty(scanner, "Enter Doctor's Name:");
        String contact = InputHelper.readNonEmpty(scanner, "Enter Doctor's Contact Number:");
        int age = InputHelper.readPositiveInt(scanner, "Enter Doctor's Age:");
        String specialization = InputHelper.readNonEmpty(scanner, "Enter Doctor's Specialization:");

        doctors.add(new Doctor(id, name, contact, age, specialization));
        System.out.println("Doctor added successfully.");
    }

    public void displayDetailsById(Scanner scanner) {
        String id = InputHelper.readNonEmpty(scanner, "Enter ID to display details:");

        Patient patient = findPatientById(id);
        if (patient != null) {
            System.out.println("Patient Details:");
            patient.displayDetails();
            return;
        }

        Doctor doctor = findDoctorById(id);
        if (doctor != null) {
            System.out.println("Doctor Details:");
            doctor.displayDetails();
            return;
        }

        System.out.println("No details found for the given ID.");
    }

    public void editPatientDetails(Scanner scanner) {
        String id = InputHelper.readNonEmpty(scanner, "Enter Patient's ID to edit details:");
        Patient patient = findPatientById(id);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("Choose what to edit:\n1. Name\n2. Contact Number\n3. Age");
        String editChoice = scanner.nextLine().trim();
        switch (editChoice) {
            case "1":
                patient.setName(InputHelper.readNonEmpty(scanner, "Enter new name:"));
                System.out.println("Patient name updated successfully.");
                break;
            case "2":
                patient.setContactNumber(InputHelper.readNonEmpty(scanner, "Enter new contact number:"));
                System.out.println("Patient contact number updated successfully.");
                break;
            case "3":
                patient.setAge(InputHelper.readPositiveInt(scanner, "Enter new age:"));
                System.out.println("Patient age updated successfully.");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    public void editDoctorDetails(Scanner scanner) {
        String id = InputHelper.readNonEmpty(scanner, "Enter Doctor's ID to edit details:");
        Doctor doctor = findDoctorById(id);
        if (doctor == null) {
            System.out.println("Doctor not found.");
            return;
        }

        System.out.println("Choose what to edit:\n1. Name\n2. Contact Number\n3. Age");
        String editChoice = scanner.nextLine().trim();
        switch (editChoice) {
            case "1":
                doctor.setName(InputHelper.readNonEmpty(scanner, "Enter new name:"));
                System.out.println("Doctor name updated successfully.");
                break;
            case "2":
                doctor.setContactNumber(InputHelper.readNonEmpty(scanner, "Enter new contact number:"));
                System.out.println("Doctor contact number updated successfully.");
                break;
            case "3":
                doctor.setAge(InputHelper.readPositiveInt(scanner, "Enter new age:"));
                System.out.println("Doctor age updated successfully.");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    public void displayAllDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }
        System.out.println("List of Doctors:");
        for (Doctor doctor : doctors) {
            doctor.displayDetails();
        }
    }

    public void deletePatient(Scanner scanner) {
        if (patients.isEmpty()) {
            System.out.println("No patients registered to delete.");
            return;
        }
        String id = InputHelper.readNonEmpty(scanner, "Enter Patient's ID to delete:");
        Patient patient = findPatientById(id);
        if (patient != null) {
            patients.remove(patient);
            System.out.println("Patient deleted successfully.");
            return;
        }
        System.out.println("Patient not found.");
    }

    public void bookAppointment(Scanner scanner) {
        String patientId = InputHelper.readNonEmpty(scanner, "Enter Patient's ID:");
        String doctorId = InputHelper.readNonEmpty(scanner, "Enter Doctor's ID:");

        if (findPatientById(patientId) == null || findDoctorById(doctorId) == null) {
            System.out.println("Invalid Patient ID or Doctor ID.");
            return;
        }

        String date = InputHelper.readNonEmpty(scanner, "Enter Appointment Date:");
        appointments.add(new Appointment(patientId, doctorId, date));
        System.out.println("Appointment booked successfully.");
    }

    public void displayAllAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments booked.");
            return;
        }
        System.out.println("List of Appointments:");
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println((i + 1) + ". " + appointments.get(i));
        }
    }

    private Patient findPatientById(String id) {
        for (Patient patient : patients) {
            if (patient.getId().equals(id)) {
                return patient;
            }
        }
        return null;
    }

    private Doctor findDoctorById(String id) {
        for (Doctor doctor : doctors) {
            if (doctor.getId().equals(id)) {
                return doctor;
            }
        }
        return null;
    }
}

class LoginSignup {
    private final List<User> users = new ArrayList<>();
    private final ClinicService clinicService = new ClinicService();

    public void options() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nChoose an option:\n1. Login\n2. Signup\n3. Exit");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    login(scanner);
                    break;
                case "2":
                    signup(scanner);
                    break;
                case "3":
                    running = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
    }

    public void signup(Scanner scanner) {
        String username = InputHelper.readNonEmpty(scanner, "Enter your username:");
        String id = "U" + (users.size() + 1);
        System.out.println("Your ID is: " + id);
        String password = InputHelper.readNonEmpty(scanner, "Choose a password:");

        users.add(new User(id, username, password));
        System.out.println("Signup successful. You can now login.");
    }

    public void login(Scanner scanner) {
        String id = InputHelper.readNonEmpty(scanner, "Enter your ID:");
        String password = InputHelper.readNonEmpty(scanner, "Enter your password:");

        for (User user : users) {
            if (user.getId().equals(id) && user.getPassword().equals(password)) {
                System.out.println("Login successful. Welcome, " + user.getUsername() + "!");
                runDashboard(scanner);
                return;
            }
        }
        System.out.println("Invalid ID or password. Please try again.");
    }

    private void runDashboard(Scanner scanner) {
        boolean inSession = true;

        while (inSession) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Input Patient Details");
            System.out.println("2. Input Doctor Details");
            System.out.println("3. Display Details");
            System.out.println("4. Book Appointment");
            System.out.println("5. Display All Doctors");
            System.out.println("6. Edit Patient Details");
            System.out.println("7. Edit Doctor Details");
            System.out.println("8. Display All Appointments");
            System.out.println("9. Delete Patient");
            System.out.println("10. Logout");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    clinicService.addPatient(scanner);
                    break;
                case "2":
                    clinicService.addDoctor(scanner);
                    break;
                case "3":
                    clinicService.displayDetailsById(scanner);
                    break;
                case "4":
                    clinicService.bookAppointment(scanner);
                    break;
                case "5":
                    clinicService.displayAllDoctors();
                    break;
                case "6":
                    clinicService.editPatientDetails(scanner);
                    break;
                case "7":
                    clinicService.editDoctorDetails(scanner);
                    break;
                case "8":
                    clinicService.displayAllAppointments();
                    break;
                case "9":
                    clinicService.deletePatient(scanner);
                    break;
                case "10":
                    inSession = false;
                    System.out.println("Logged out.");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
    }
}

public class oopj {
    public static void main(String[] args) {
        LoginSignup app = new LoginSignup();
        app.options();
    }
}
