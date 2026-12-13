public class Doctor extends Person {

    // Private variables to store doctor details
    private int doctorId;
    private String specialization;

    // Constructor to initialize doctor details
    public Doctor(String name, int age, String phone,
                  int doctorId, String specialization) {

        // Call the parent class constructor to initialize common details
        super(name, age, phone);

        // Assign values to doctor-specific variables
        this.doctorId = doctorId;
        this.specialization = specialization;
    }

    // Getter method to return doctor ID
    public int getDoctorId() {
        return doctorId;
    }

    // Overriding the parent class displayDetails() method
    @Override
    public void displayDetails() {

        // Call the parent class method to display common details
        super.displayDetails();

        // Display doctor-specific details
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Specialization: " + specialization);
    }
}
