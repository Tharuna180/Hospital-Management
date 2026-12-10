
public class Doctor extends Person {

    private int doctorId;
    private String specialization;

    public Doctor(String name, int age, String phone,
                  int doctorId, String specialization) {

        super(name, age, phone);
        this.doctorId = doctorId;
        this.specialization = specialization;
    }

    public int getDoctorId() {
        return doctorId;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Specialization: " + specialization);
    }
}
