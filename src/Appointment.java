public class Appointment {

    // Private variables to store appointment details
    private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String date;

    // Constructor to initialize appointment details
    public Appointment(int appointmentId, Patient patient,
                       Doctor doctor, String date) {

        // Assign the given values to instance variables
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    // Method to display appointment details
    public void displayAppointment() {

        // Display appointment ID
        System.out.println("Appointment ID: " + appointmentId);

        // Display the patient's name using getter method
        System.out.println("Patient: " + patient.getName());

        // Display the doctor's name using getter method
        System.out.println("Doctor: " + doctor.getName());

        // Display appointment date
        System.out.println("Date: " + date);
    }
}
