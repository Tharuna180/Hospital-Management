public class Person {

    // Private variables to store common personal details
    private String name;
    private int age;
    private String phone;

    // Constructor to initialize person details
    public Person(String name, int age, String phone) {

        // Assign constructor values to instance variables
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    // Getter method to return name
    public String getName() {
        return name;
    }

    // Getter method to return age
    public int getAge() {
        return age;
    }

    // Getter method to return phone number
    public String getPhone() {
        return phone;
    }

    // Method to display personal details
    public void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phone);
    }
}
