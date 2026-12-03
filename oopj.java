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
    protected String id;
    protected String name;
    protected String contactNumber;
    protected String age;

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

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public abstract void inputDetails(Scanner scanner);

    public void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Age: " + age);
    }
}

class Patient extends Person {
    @Override
    public void inputDetails(Scanner scanner) {
        System.out.println("Enter Patient's ID: ");
        this.id = scanner.nextLine().trim();
        System.out.println("Enter Patient's Name: ");
        this.name = scanner.nextLine().trim();
        System.out.println("Enter Patient's Contact Number: ");
        this.contactNumber = scanner.nextLine().trim();
        System.out.println("Enter Patient's Age: ");
        this.age = scanner.nextLine().trim();
    }
}

class Doctor extends Person {
    private String specialization;

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public void inputDetails(Scanner scanner) {
        System.out.println("Enter Doctor's ID: ");
        this.id = scanner.nextLine().trim();
        System.out.println("Enter Doctor's Name: ");
        this.name = scanner.nextLine().trim();
        System.out.println("Enter Doctor's Contact Number: ");
        this.contactNumber = scanner.nextLine().trim();
        System.out.println("Enter Doctor's Age: ");
        this.age = scanner.nextLine().trim();
        System.out.println("Enter Doctor's Specialization: ");
        String spec = scanner.nextLine().trim();
        while (spec.isEmpty()) {
            System.out.println("Specialization cannot be empty. Enter Doctor's Specialization: ");
            spec = scanner.nextLine().trim();
        }
        this.specialization = spec;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Specialization: " + specialization);
    }
}

class LoginSignup {
    private final List<User> users = new ArrayList<>();
    private final List<Patient> patients = new ArrayList<>();
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();

    public void options() {
        Scanner scanner = new Scanner(System.in);
        boolean loop = true;

        while (loop) {
            System.out.println("Choose an option:");
            System.out.println("1. Login");
            System.out.println("2. Signup");
            System.out.println("3. Exit");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    login(scanner);
                    break;
                case "2":
                    signup(scanner);
                    break;
                case "3":
                    loop = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
    }

    public void login(Scanner scanner) {
        System.out.println("Enter your ID:");
        String id = scanner.nextLine().trim();
        System.out.println("Enter your password:");
        String pass = scanner.nextLine().trim();

        for (User user : users) {
            if (user.getId().equals(id) && user.getPassword().equals(pass)) {
                System.out.println("Login successful. Welcome, " + user.getUsername() + "!");
                runDashboard(scanner);
                return;
            }
        }
        System.out.println("Invalid ID or password. Please try again.");
    }

    private void runDashboard(Scanner scanner) {
        boolean loop = true;

        while (loop) {
            System.out.println("Choose an option:");
            System.out.println("1. Input Patient Details");
            System.out.println("2. Input Doctor Details");
            System.out.println("3. Display Details");
            System.out.println("4. Book Appointment");
            System.out.println("5. Display All Doctors");
            System.out.println("6. Edit Patient Details");
            System.out.println("7. Edit Doctor Details");
            System.out.println("8. Display All Appointments");
            System.out.println("9. Delete Patient");
            System.out.println("10. Exit");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    Patient patient = new Patient();
                    patient.inputDetails(scanner);
                    patients.add(patient);
                    break;
                case "2":
                    Doctor doctor = new Doctor();
                    doctor.inputDetails(scanner);
                    doctors.add(doctor);
                    break;
                case "3":
                    displayDetailsById(scanner);
                    break;
                case "4":
                    bookAppointment(scanner);
                    break;
                case "5":
                    displayAllDoctors();
                    break;
                case "6":
                    editPatientDetails(scanner);
                    break;
                case "7":
                    editDoctorDetails(scanner);
                    break;
                case "8":
                    displayAllAppointments();
                    break;
                case "9":
                    deletePatient(scanner);
                    break;
                case "10":
                    loop = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
    }

    private Patient findPatientById(String id) {
        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    private Doctor findDoctorById(String id) {
        for (Doctor d : doctors) {
            if (d.getId().equals(id)) {
                return d;
            }
        }
        return null;
    }

    private void displayDetailsById(Scanner scanner) {
        System.out.println("Enter ID to display details:");
        String idToSearch = scanner.nextLine().trim();

        Patient patient = findPatientById(idToSearch);
        if (patient != null) {
            System.out.println("Patient Details:");
            patient.displayDetails();
            return;
        }

        Doctor doctor = findDoctorById(idToSearch);
        if (doctor != null) {
            System.out.println("Doctor Details:");
            doctor.displayDetails();
            return;
        }

        System.out.println("No details found for the given ID.");
    }

    public void editPatientDetails(Scanner scanner) {
        System.out.println("Enter Patient's ID to edit details:");
        String patientID = scanner.nextLine().trim();
        Patient patient = findPatientById(patientID);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("Choose what to edit:");
        System.out.println("1. Name");
        System.out.println("2. Contact Number");
        System.out.println("3. Age");

        String editChoice = scanner.nextLine().trim();
        switch (editChoice) {
            case "1":
                System.out.println("Enter new name:");
                String newName = scanner.nextLine().trim();
                if (newName.isEmpty()) {
                    System.out.println("Invalid name. Input cannot be empty.");
                    return;
                }
                patient.setName(newName);
                System.out.println("Patient name updated successfully.");
                break;
            case "2":
                System.out.println("Enter new contact number:");
                String newContactNumber = scanner.nextLine().trim();
                if (newContactNumber.isEmpty()) {
                    System.out.println("Invalid contact number. Input cannot be empty.");
                    return;
                }
                patient.setContactNumber(newContactNumber);
                System.out.println("Patient contact number updated successfully.");
                break;
            case "3":
                System.out.println("Enter new age:");
                String newAge = scanner.nextLine().trim();
                if (newAge.isEmpty()) {
                    System.out.println("Invalid age. Input cannot be empty.");
                    return;
                }
                patient.setAge(newAge);
                System.out.println("Patient age updated successfully.");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    public void editDoctorDetails(Scanner scanner) {
        System.out.println("Enter Doctor's ID to edit details:");
        String doctorID = scanner.nextLine().trim();
        Doctor doctor = findDoctorById(doctorID);

        if (doctor == null) {
            System.out.println("Doctor not found.");
            return;
        }

        System.out.println("Choose what to edit:");
        System.out.println("1. Name");
        System.out.println("2. Contact Number");
        System.out.println("3. Age");

        String editChoice = scanner.nextLine().trim();
        switch (editChoice) {
            case "1":
                System.out.println("Enter new name:");
                String newName = scanner.nextLine().trim();
                if (newName.isEmpty()) {
                    System.out.println("Invalid name. Input cannot be empty.");
                    return;
                }
                doctor.setName(newName);
                System.out.println("Doctor name updated successfully.");
                break;
            case "2":
                System.out.println("Enter new contact number:");
                String newContactNumber = scanner.nextLine().trim();
                if (newContactNumber.isEmpty()) {
                    System.out.println("Invalid contact number. Input cannot be empty.");
                    return;
                }
                doctor.setContactNumber(newContactNumber);
                System.out.println("Doctor contact number updated successfully.");
                break;
            case "3":
                System.out.println("Enter new age:");
                String newAge = scanner.nextLine().trim();
                try {
                    int parsedAge = Integer.parseInt(newAge);
                    if (parsedAge <= 0) {
                        System.out.println("Invalid age. Please enter a positive number.");
                        return;
                    }
                    doctor.setAge(String.valueOf(parsedAge));
                    System.out.println("Doctor age updated successfully.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid age. Please enter a valid number.");
                }
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    public void displayAllDoctors() {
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
        System.out.println("Enter Patient's ID to delete:");
        String patientID = scanner.nextLine().trim();
        Patient patient = findPatientById(patientID);
        if (patient != null) {
            patients.remove(patient);
            System.out.println("Patient deleted successfully.");
            return;
        }
        System.out.println("Patient not found.");
    }

    public void bookAppointment(Scanner scanner) {
        System.out.println("Enter Patient's ID:");
        String patientID = scanner.nextLine().trim();
        System.out.println("Enter Doctor's ID:");
        String doctorID = scanner.nextLine().trim();

        if (findPatientById(patientID) != null && findDoctorById(doctorID) != null) {
            System.out.println("Enter Appointment Date:");
            String date = scanner.nextLine().trim();
            while (date.isEmpty()) {
                System.out.println("Date cannot be empty. Enter Appointment Date:");
                date = scanner.nextLine().trim();
            }
            appointments.add(new Appointment(patientID, doctorID, date));
            System.out.println("Appointment booked successfully.");
        } else {
            System.out.println("Invalid Patient ID or Doctor ID.");
        }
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

    public void signup(Scanner scanner) {
        System.out.println("Enter your username:");
        String username = scanner.nextLine().trim();
        String id = "U" + (users.size() + 1);
        System.out.println("Your ID is: " + id);
        System.out.println("Choose a password:");
        String pass = scanner.nextLine().trim();

        users.add(new User(id, username, pass));
        System.out.println("Signup successful. You can now login.");
    }
}

public class oopj {
    public static void main(String[] args) {
        LoginSignup user = new LoginSignup();
        user.options();
    }
}
