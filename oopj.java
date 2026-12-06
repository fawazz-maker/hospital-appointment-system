import java.util.ArrayList;
import java.util.Scanner;

class Appointment {
    private final String patientId;
    private final String doctorId;
    private final String date;

    public Appointment(String patientId, String doctorId, String date) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Patient ID: " + patientId + " | Doctor ID: " + doctorId + " | Date: " + date;
    }
}

class LoginSignup {
    private static final String[][] users = new String[100][3]; // [id, username, password]
    private static int userCount = 0;

    public static void options() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("Choose an option:");
            System.out.println("1. Login");
            System.out.println("2. Signup");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    login(scanner);
                    break;
                case 2:
                    signup(scanner);
                    break;
                case 3:
                    running = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
    }

    public static void login(Scanner scanner) {
        System.out.println("Enter your ID:");
        String id = scanner.nextLine().trim();
        System.out.println("Enter your password:");
        String pass = scanner.nextLine().trim();

        for (int i = 0; i < userCount; i++) {
            if (users[i][0].equals(id) && users[i][2].equals(pass)) {
                System.out.println("Login successful. Welcome, " + users[i][1] + "!");
                runClinicMenu(scanner);
                return;
            }
        }
        System.out.println("Invalid ID or password. Please try again.");
    }

    private static void runClinicMenu(Scanner scanner) {
        ArrayList<Patient> patients = new ArrayList<>();
        ArrayList<Doctor> doctors = new ArrayList<>();
        ArrayList<Appointment> appointments = new ArrayList<>();
        boolean running = true;

        while (running) {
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

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    Patient patient = new Patient();
                    patient.inputDetails(scanner);
                    patients.add(patient);
                    break;
                case 2:
                    Doctor doctor = new Doctor();
                    doctor.inputDetails(scanner);
                    doctors.add(doctor);
                    break;
                case 3:
                    displayPersonById(scanner, patients, doctors);
                    break;
                case 4:
                    bookAppointment(scanner, patients, doctors, appointments);
                    break;
                case 5:
                    displayAllDoctors(doctors);
                    break;
                case 6:
                    editPatientDetails(scanner, patients);
                    break;
                case 7:
                    editDoctorDetails(scanner, doctors);
                    break;
                case 8:
                    displayAllAppointments(appointments);
                    break;
                case 9:
                    deletePatient(scanner, patients);
                    break;
                case 10:
                    running = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
    }

    private static void displayPersonById(Scanner scanner, ArrayList<Patient> patients, ArrayList<Doctor> doctors) {
        System.out.println("Enter ID to display details:");
        String idToSearch = scanner.nextLine().trim();

        Patient patient = findPatientById(patients, idToSearch);
        if (patient != null) {
            System.out.println("Patient Details:");
            patient.displayDetails();
            return;
        }

        Doctor doctor = findDoctorById(doctors, idToSearch);
        if (doctor != null) {
            System.out.println("Doctor Details:");
            doctor.displayDetails();
            return;
        }

        System.out.println("No details found for the given ID.");
    }

    public static void editPatientDetails(Scanner scanner, ArrayList<Patient> patients) {
        System.out.println("Enter Patient's ID to edit details:");
        String patientID = scanner.nextLine().trim();
        Patient patient = findPatientById(patients, patientID);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        editCommonPersonField(scanner, patient, "Patient");
    }

    public static void editDoctorDetails(Scanner scanner, ArrayList<Doctor> doctors) {
        System.out.println("Enter Doctor's ID to edit details:");
        String doctorID = scanner.nextLine().trim();
        Doctor doctor = findDoctorById(doctors, doctorID);

        if (doctor == null) {
            System.out.println("Doctor not found.");
            return;
        }

        editCommonPersonField(scanner, doctor, "Doctor");
    }

    private static void editCommonPersonField(Scanner scanner, Person person, String roleLabel) {
        System.out.println("Choose what to edit:");
        System.out.println("1. Name");
        System.out.println("2. Contact Number");
        System.out.println("3. Age");

        int editChoice = scanner.nextInt();
        scanner.nextLine();

        switch (editChoice) {
            case 1:
                System.out.println("Enter new name:");
                String newName = scanner.nextLine().trim();
                if (newName.isEmpty()) {
                    System.out.println("Invalid name. Input cannot be empty.");
                    return;
                }
                person.setName(newName);
                System.out.println(roleLabel + " name updated successfully.");
                break;
            case 2:
                System.out.println("Enter new contact number:");
                String newContact = scanner.nextLine().trim();
                if (newContact.isEmpty()) {
                    System.out.println("Invalid contact number. Input cannot be empty.");
                    return;
                }
                person.setContactNumber(newContact);
                System.out.println(roleLabel + " contact number updated successfully.");
                break;
            case 3:
                System.out.println("Enter new age:");
                String ageInput = scanner.nextLine().trim();
                try {
                    int parsedAge = Integer.parseInt(ageInput);
                    if (parsedAge <= 0) {
                        System.out.println("Invalid age. Please enter a positive number.");
                        return;
                    }
                    person.setAge(String.valueOf(parsedAge));
                    System.out.println(roleLabel + " age updated successfully.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid age. Please enter a valid number.");
                }
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    public static void displayAllDoctors(ArrayList<Doctor> doctors) {
        System.out.println("List of Doctors:");
        for (Doctor doctor : doctors) {
            doctor.displayDetails();
        }
    }

    public static void deletePatient(Scanner scanner, ArrayList<Patient> patients) {
        if (patients.isEmpty()) {
            System.out.println("No patients registered to delete.");
            return;
        }
        System.out.println("Enter Patient's ID to delete:");
        String patientID = scanner.nextLine().trim();
        Patient patient = findPatientById(patients, patientID);

        if (patient != null) {
            patients.remove(patient);
            System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    public static void bookAppointment(Scanner scanner, ArrayList<Patient> patients, ArrayList<Doctor> doctors, ArrayList<Appointment> appointments) {
        System.out.println("Enter Patient's ID:");
        String patientID = scanner.nextLine().trim();
        System.out.println("Enter Doctor's ID:");
        String doctorID = scanner.nextLine().trim();

        if (findPatientById(patients, patientID) != null && findDoctorById(doctors, doctorID) != null) {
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

    public static void displayAllAppointments(ArrayList<Appointment> appointments) {
        if (appointments.isEmpty()) {
            System.out.println("No appointments booked.");
            return;
        }
        System.out.println("List of Appointments:");
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println((i + 1) + ". " + appointments.get(i));
        }
    }

    public static void signup(Scanner scanner) {
        System.out.println("Enter your username:");
        String username = scanner.nextLine().trim();
        String id = "U" + (userCount + 1);
        System.out.println("Your ID is: " + id);
        System.out.println("Choose a password:");
        String pass = scanner.nextLine().trim();

        users[userCount][0] = id;
        users[userCount][1] = username;
        users[userCount][2] = pass;
        userCount++;

        System.out.println("Signup successful. You can now login.");
    }

    private static Patient findPatientById(ArrayList<Patient> patients, String id) {
        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(ArrayList<Doctor> doctors, String id) {
        for (Doctor d : doctors) {
            if (d.getId().equals(id)) {
                return d;
            }
        }
        return null;
    }
}

abstract class Person {
    private String id;
    private String name;
    private String contactNumber;
    private String age;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    protected void inputCommonDetails(Scanner scanner, String roleLabel) {
        System.out.println("Enter " + roleLabel + "'s ID: ");
        setId(scanner.nextLine().trim());
        System.out.println("Enter " + roleLabel + "'s Name: ");
        setName(scanner.nextLine().trim());
        System.out.println("Enter " + roleLabel + "'s Contact Number: ");
        setContactNumber(scanner.nextLine().trim());
        System.out.println("Enter " + roleLabel + "'s Age: ");
        setAge(scanner.nextLine().trim());
    }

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
        inputCommonDetails(scanner, "Patient");
    }
}

class Doctor extends Person {
    private String specialization;

    @Override
    public void inputDetails(Scanner scanner) {
        inputCommonDetails(scanner, "Doctor");
        System.out.println("Enter Doctor's Specialization: ");
        String specInput = scanner.nextLine().trim();
        while (specInput.isEmpty()) {
            System.out.println("Specialization cannot be empty. Enter Doctor's Specialization: ");
            specInput = scanner.nextLine().trim();
        }
        setSpecialization(specInput);
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Specialization: " + specialization);
    }
}

public class oopj {
    public static void main(String[] args) {
        LoginSignup user = new LoginSignup();
        user.options();
    }
}
