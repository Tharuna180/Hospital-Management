
public class Patient extends Person {

    private int patientId;
    private String disease;

    public Patient(String name, int age, String phone,
                   int patientId, String disease) {

        super(name, age, phone);

        this.patientId = patientId;
        this.disease = disease;
    }
    public int getPatientId() {
    return patientId;
}

    public void displayDetails() {

        super.displayDetails();

        System.out.println("Patient ID: " + patientId);
        System.out.println("Disease: " + disease);
    }
}
