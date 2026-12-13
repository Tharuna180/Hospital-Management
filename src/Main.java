import java.util.*;

public class Main {

    // Scanner is used to get input from the user
    static Scanner sc = new Scanner(System.in);

    // ArrayLists store patient, doctor and appointment objects
    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        // Menu repeats until the user selects Exit
        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. View Patients");
            System.out.println("4. View Doctors");
            System.out.println("5. Book Appointment");
            System.out.println("6. Generate Bill");
            System.out.println("7. Exit");

            // Get the user's menu choice
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            // Perform an operation based on the choice
            switch (choice) {

                case 1:
                    registerPatient(); // Call patient registration method
                    break;

                case 2:
                    addDoctor(); // Call doctor adding method
                    break;

                case 3:
                    viewPatients(); // Display all patients
                    break;

                case 4:
                    viewDoctors(); // Display all doctors
                    break;

                case 5:
                    bookAppointment(); // Book a patient appointment
                    break;

                case 6:
                    generateBill(); // Generate a patient bill
                    break;

                case 7:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }

    // Method to register a new patient
    static void registerPatient() {

        // Get patient details from the user
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        // Create a new Patient object using the entered details
        Patient p = new Patient(name, age, phone, id, disease);

        // Add the patient object to the ArrayList
        patients.add(p);

        System.out.println("Patient Registered Successfully!");
    }

    // Method to add a new doctor
    static void addDoctor() {

        // Get doctor details from the user
        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        // Create a new Doctor object
        Doctor d = new Doctor(name, age, phone, id, specialization);

        // Add the doctor object to the ArrayList
        doctors.add(d);

        System.out.println("Doctor Added Successfully!");
    }

    // Method to display all registered patients
    static void viewPatients() {

        // Check whether the patient list is empty
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return; // Stop the method
        }

        // Visit each patient object and display its details
        for (Patient p : patients) {
            System.out.println("\n--- Patient Details ---");
            p.displayDetails();
        }
    }

    // Method to display all available doctors
    static void viewDoctors() {

        // Check whether the doctor list is empty
        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
            return; // Stop the method
        }

        // Visit each doctor object and display its details
        for (Doctor d : doctors) {
            System.out.println("\n--- Doctor Details ---");
            d.displayDetails();
        }
    }

    // Method to book an appointment
    static void bookAppointment() {

        // Check whether patients and doctors are available
        if (patients.isEmpty() || doctors.isEmpty()) {
            System.out.println("Register a patient and add a doctor first!");
            return;
        }

        // Get patient ID and doctor ID
        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        int did = sc.nextInt();
        sc.nextLine();

        // Initially, no patient or doctor is selected
        Patient selectedPatient = null;
        Doctor selectedDoctor = null;

        // Search for the patient using the entered patient ID
        for (Patient p : patients) {
            if (p.getPatientId() == pid) {
                selectedPatient = p;
                break; // Stop searching when patient is found
            }
        }

        // Search for the doctor using the entered doctor ID
        for (Doctor d : doctors) {
            if (d.getDoctorId() == did) {
                selectedDoctor = d;
                break; // Stop searching when doctor is found
            }
        }

        // Check whether both patient and doctor were found
        if (selectedPatient == null || selectedDoctor == null) {
            System.out.println("Invalid Patient or Doctor ID!");
            return;
        }

        // Get the appointment date
        System.out.print("Enter Appointment Date: ");
        String date = sc.nextLine();

        // Create a new appointment object
        Appointment a = new Appointment(
            appointments.size() + 1, // Generate appointment ID
            selectedPatient,         // Selected patient
            selectedDoctor,          // Selected doctor
            date                     // Appointment date
        );

        // Store the appointment in the ArrayList
        appointments.add(a);

        System.out.println("Appointment Booked Successfully!");
    }

    // Method to generate a patient bill
    static void generateBill() {

        // Create a Billing object
        Billing b = new Billing();

        // Get consultation fee
        System.out.print("Enter Consultation Fee: ");
        int consultation = sc.nextInt();

        // Ask whether medicine fee should be included
        System.out.print("Include Medicine Fee? (1.Yes / 2.No): ");
        int option = sc.nextInt();

        // If yes, calculate bill with consultation and medicine fees
        if (option == 1) {
            System.out.print("Enter Medicine Fee: ");
            int medicine = sc.nextInt();

            // Call overloaded method with two arguments
            b.generateBill(consultation, medicine);

        } else {
            // Call overloaded method with one argument
            b.generateBill(consultation);
        }
    }
}
