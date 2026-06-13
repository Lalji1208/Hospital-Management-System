# Hospital Management Database System

## Overview

The Hospital Management Database System is a desktop-based application developed using Java Swing, JDBC, and MySQL. The system provides an efficient way to manage hospital operations including patient records, doctor information, departments, appointments, and billing.

The application follows a layered architecture using Data Access Objects (DAO) for database communication and provides a user-friendly graphical interface for performing CRUD operations and hospital management tasks.

---

## Technologies Used

### Frontend

* Java Swing

### Backend

* Java
* JDBC (Java Database Connectivity)

### Database

* MySQL 8.0

### Development Environment

* Eclipse IDE
* MySQL Workbench

---

## Features

### Patient Management

* Add Patient
* Search Patient
* Update Patient
* Delete Patient
* Search using Stored Procedure

### Doctor Management

* Add Doctor
* Search Doctor
* Update Doctor
* Delete Doctor
* Department Assignment

### Department Management

* Add Department
* Search Department
* Update Department
* Delete Department

### Appointment Management

* Book Appointment
* Search Appointment
* Update Appointment
* Cancel Appointment
* Appointment Validation
* Prevention of Duplicate Appointments
* Doctor Availability Validation

### Billing Management

* Generate Bill
* Search Bill
* Mark Bill as Paid
* Automatic Appointment Completion after Payment
* Prevention of Duplicate Bills

---

## Database Features

### Stored Procedures

#### BookAppointment

Used for appointment booking with the following validations:

* Appointment date cannot be in the past
* Duplicate appointments are not allowed
* Doctors cannot be double-booked

#### SearchPatientById

Used to retrieve patient information using Patient ID.

---

### Triggers

#### trg_prevent_completed_cancel

Prevents completed appointments from being cancelled.

#### trg_complete_appointment

Automatically updates appointment status to "Completed" when the corresponding bill payment status becomes "Paid".

---

## Database Tables

### Patients

* PatientID (PK)
* FirstName
* LastName
* Gender
* DateOfBirth
* Phone
* Email
* Address

### Doctors

* DoctorID (PK)
* FirstName
* LastName
* Specialization
* Phone
* Email
* DepartmentID (FK)

### Departments

* DepartmentID (PK)
* DepartmentName
* Location

### Appointments

* AppointmentID (PK)
* PatientID (FK)
* DoctorID (FK)
* AppointmentDate
* Status

### Bills

* BillID (PK)
* AppointmentID (FK)
* Amount
* PaymentStatus
* BillDate

---

## Database Relationships

* One Department can have many Doctors.
* One Doctor can have many Appointments.
* One Patient can have many Appointments.
* One Appointment can have one Bill.

---

## Transaction Management

The Billing module uses database transactions to ensure consistency during bill generation.

### Commit Scenario

* Bill record inserted successfully.
* Transaction committed.

### Rollback Scenario

* Bill insertion fails.
* Transaction rolled back.

---

## Project Structure

```text
src
│
├── database
│   └── DatabaseConnection.java
│
├── model
│   ├── Patient.java
│   ├── Doctor.java
│   ├── Department.java
│   ├── Appointment.java
│   └── Bill.java
│
├── dao
│   ├── PatientDAO.java
│   ├── DoctorDAO.java
│   ├── DepartmentDAO.java
│   ├── AppointmentDAO.java
│   └── BillDAO.java
│
├── ui
│   ├── LoginForm.java
│   ├── Dashboard.java
│   ├── PatientForm.java
│   ├── DoctorForm.java
│   ├── DepartmentForm.java
│   ├── AppointmentForm.java
│   └── BillingForm.java
│
└── main
    └── Main.java
```

---

## How to Run

### Prerequisites

* Java JDK 22
* MySQL Server 8.0
* MySQL Workbench
* Eclipse IDE

### Steps

1. Create the database in MySQL.
2. Execute all table creation scripts.
3. Create stored procedures and triggers.
4. Configure database credentials in:

```java
DatabaseConnection.java
```

5. Import the project into Eclipse.
6. Run:

```java
Main.java
```

---

## Future Enhancements

* Prescription Management Module
* User Authentication and Roles
* Report Generation
* Dashboard Analytics
* PDF Bill Generation
* Doctor Schedule Management

---

## Author

Hetal Poriya

Master's in Computer Science

Hospital Management Database System Project
