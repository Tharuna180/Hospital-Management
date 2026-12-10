
import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. View Patients");
            System.out.println("4. View Doctors");
            System.out.println("5. Book Appointment");
            System.out.println("6. Generate Bill");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    addDoctor();
                    break;

                case 3:
                    viewPatients();
                    break;

                case 4:
                    viewDoctors();
                    break;

                case 5:
                    bookAppointment();
                    break;

                case 6:
                    generateBill();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }

    static void registerPatient() {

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

        Patient p = new Patient(name, age, phone, id, disease);

        patients.add(p);

        System.out.println("Patient Registered Successfully!");
    }

    static void addDoctor() {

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

        Doctor d = new Doctor(name, age, phone, id, specialization);

        doctors.add(d);

        System.out.println("Doctor Added Successfully!");
    }

    static void viewPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        for (Patient p : patients) {
            System.out.println("\n--- Patient Details ---");
            p.displayDetails();
        }
    }

    static void viewDoctors() {

        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }

        for (Doctor d : doctors) {
            System.out.println("\n--- Doctor Details ---");
            d.displayDetails();
        }
    }

    static void bookAppointment() {

        if (patients.isEmpty() || doctors.isEmpty()) {
            System.out.println("Register a patient and add a doctor first!");
            return;
        }

        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        int did = sc.nextInt();
        sc.nextLine();

        Patient selectedPatient = null;
        Doctor selectedDoctor = null;

        for (Patient p : patients) {
            if (p.getPatientId() == pid) {
                selectedPatient = p;
                break;
            }
        }

        for (Doctor d : doctors) {
            if (d.getDoctorId() == did) {
                selectedDoctor = d;
                break;
            }
        }

        if (selectedPatient == null || selectedDoctor == null) {
            System.out.println("Invalid Patient or Doctor ID!");
            return;
        }

        System.out.print("Enter Appointment Date: ");
        String date = sc.nextLine();

        Appointment a = new Appointment(
            appointments.size() + 1,
            selectedPatient,
            selectedDoctor,
            date
        );

        appointments.add(a);

        System.out.println("Appointment Booked Successfully!");
    }

    static void generateBill() {

        Billing b = new Billing();

        System.out.print("Enter Consultation Fee: ");
        int consultation = sc.nextInt();

        System.out.print("Include Medicine Fee? (1.Yes / 2.No): ");
        int option = sc.nextInt();

        if (option == 1) {
            System.out.print("Enter Medicine Fee: ");
            int medicine = sc.nextInt();

            b.generateBill(consultation, medicine);
        } else {
            b.generateBill(consultation);
        }
    }
}
