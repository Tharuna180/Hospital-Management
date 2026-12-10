# Hospital Management System

## About the Project
The Hospital Management System is a console-based Java application developed using Object-Oriented Programming (OOP) concepts. It helps manage basic hospital activities such as patient registration, doctor details, appointment booking, and billing.

## Features
- Register new patients
- Add doctor details
- View patient information
- View doctor information
- Book appointments
- Generate patient bills
- Menu-driven console interface

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- ArrayList
- VS Code

## OOP Concepts Implemented
1. **Encapsulation:** Private variables with getter methods.
2. **Inheritance:** Patient and Doctor classes inherit from the Person class.
3. **Method Overriding:** Patient and Doctor classes override the `displayDetails()` method.
4. **Method Overloading:** The Billing class uses overloaded `generateBill()` methods.

## Project Structure
```text
Hospital-Management-System/
│
├── src/
│   ├── Main.java
│   ├── Person.java
│   ├── Patient.java
│   ├── Doctor.java
│   ├── Appointment.java
│   └── Billing.java
│
├── .gitignore
└── README.md
```

## How to Run the Project

### 1. Clone the Repository
```bash
git clone https://github.com/Tharuna180/Hospital-Management.git
```

### 2. Open the Project Folder
```bash
cd Hospital-Management
```

### 3. Compile the Java Files
```bash
javac -d out src/*.java
```

### 4. Run the Application
```bash
java -cp out Main
```

## Future Improvements
- Store patient and doctor details permanently using file handling or a database.
- Add login authentication.
- Add patient search functionality.
- Generate detailed billing reports.

## Author
**Tharuna**

## License
This project is created for educational purposes.
