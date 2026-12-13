public class Patient extends Person {

    // Private variables to store patient details
    private int patientId;
    private String disease;

    // Constructor to initialize patient details
    public Patient(String name, int age, String phone,
                   int patientId, String disease) {

        // Call the parent class constructor
        super(name, age, phone);

        // Assign values to patient-specific variables
        this.patientId = patientId;
        this.disease = disease;
    }

    // Getter method to return patient ID
    public int getPatientId() {
        return patientId;
    }

    // Overriding the parent class displayDetails() method
    public void displayDetails() {

        // Call the parent class method to display common details
        super.displayDetails();

        // Display patient-specific details
        System.out.println("Patient ID: " + patientId);
        System.out.println("Disease: " + disease);
    }
}
