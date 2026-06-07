USE HospitalManagementDB;

INSERT INTO Departments (DepartmentName, Location)
VALUES
('Cardiology', 'Building A'),
('Neurology', 'Building B'),
('Orthopedics', 'Building C'),
('Pediatrics', 'Building D'),
('Dermatology', 'Building E');

INSERT INTO Doctors
(FirstName, LastName, Specialization, Phone, Email, DepartmentID)
VALUES
('John', 'Miller', 'Cardiologist', '1111111111', 'john.miller@hospital.com', 1),
('Sarah', 'Wilson', 'Cardiologist', '1111111112', 'sarah.wilson@hospital.com', 1),

('David', 'Brown', 'Neurologist', '1111111113', 'david.brown@hospital.com', 2),
('Emma', 'Taylor', 'Neurologist', '1111111114', 'emma.taylor@hospital.com', 2),

('Michael', 'Anderson', 'Orthopedic Surgeon', '1111111115', 'michael.anderson@hospital.com', 3),
('Olivia', 'Thomas', 'Orthopedic Surgeon', '1111111116', 'olivia.thomas@hospital.com', 3),

('James', 'Jackson', 'Pediatrician', '1111111117', 'james.jackson@hospital.com', 4),
('Sophia', 'White', 'Pediatrician', '1111111118', 'sophia.white@hospital.com', 4),

('Daniel', 'Harris', 'Dermatologist', '1111111119', 'daniel.harris@hospital.com', 5),
('Ava', 'Martin', 'Dermatologist', '1111111120', 'ava.martin@hospital.com', 5);

INSERT INTO Patients
(FirstName, LastName, Gender, DateOfBirth, Phone, Email, Address)
VALUES
('Robert','Smith','Male','1990-01-10','9000000001','robert1@gmail.com','Stuttgart'),
('Emily','Johnson','Female','1992-02-15','9000000002','emily2@gmail.com','Stuttgart'),
('William','Brown','Male','1988-03-20','9000000003','william3@gmail.com','Stuttgart'),
('Sophia','Jones','Female','1995-04-12','9000000004','sophia4@gmail.com','Stuttgart'),
('Liam','Garcia','Male','1993-05-05','9000000005','liam5@gmail.com','Stuttgart'),
('Mia','Martinez','Female','1996-06-18','9000000006','mia6@gmail.com','Stuttgart'),
('Noah','Rodriguez','Male','1991-07-22','9000000007','noah7@gmail.com','Stuttgart'),
('Charlotte','Davis','Female','1994-08-09','9000000008','charlotte8@gmail.com','Stuttgart'),
('Lucas','Lopez','Male','1989-09-14','9000000009','lucas9@gmail.com','Stuttgart'),
('Amelia','Wilson','Female','1997-10-11','9000000010','amelia10@gmail.com','Stuttgart'),
('Benjamin','Moore','Male','1992-11-25','9000000011','ben11@gmail.com','Stuttgart'),
('Evelyn','Taylor','Female','1990-12-19','9000000012','eve12@gmail.com','Stuttgart'),
('Henry','Anderson','Male','1987-01-08','9000000013','henry13@gmail.com','Stuttgart'),
('Harper','Thomas','Female','1994-02-17','9000000014','harper14@gmail.com','Stuttgart'),
('Alexander','Jackson','Male','1991-03-29','9000000015','alex15@gmail.com','Stuttgart'),
('Ella','White','Female','1993-04-03','9000000016','ella16@gmail.com','Stuttgart'),
('Mason','Harris','Male','1988-05-13','9000000017','mason17@gmail.com','Stuttgart'),
('Scarlett','Martin','Female','1996-06-27','9000000018','scarlett18@gmail.com','Stuttgart'),
('Ethan','Thompson','Male','1995-07-30','9000000019','ethan19@gmail.com','Stuttgart'),
('Grace','Lee','Female','1992-08-21','9000000020','grace20@gmail.com','Stuttgart');

INSERT INTO Appointments
(PatientID, DoctorID, AppointmentDate, Status)
VALUES
(1,1,'2026-06-01 09:00:00','Completed'),
(2,2,'2026-06-01 10:00:00','Completed'),
(3,3,'2026-06-01 11:00:00','Completed'),
(4,4,'2026-06-01 12:00:00','Completed'),
(5,5,'2026-06-02 09:00:00','Completed'),
(6,6,'2026-06-02 10:00:00','Completed'),
(7,7,'2026-06-02 11:00:00','Completed'),
(8,8,'2026-06-02 12:00:00','Completed'),
(9,9,'2026-06-03 09:00:00','Completed'),
(10,10,'2026-06-03 10:00:00','Completed'),

(11,1,'2026-06-03 11:00:00','Completed'),
(12,2,'2026-06-03 12:00:00','Completed'),
(13,3,'2026-06-04 09:00:00','Completed'),
(14,4,'2026-06-04 10:00:00','Completed'),
(15,5,'2026-06-04 11:00:00','Completed'),
(16,6,'2026-06-04 12:00:00','Completed'),
(17,7,'2026-06-05 09:00:00','Completed'),
(18,8,'2026-06-05 10:00:00','Completed'),
(19,9,'2026-06-05 11:00:00','Completed'),
(20,10,'2026-06-05 12:00:00','Completed'),

(1,2,'2026-06-10 09:00:00','Scheduled'),
(2,3,'2026-06-10 10:00:00','Scheduled'),
(3,4,'2026-06-10 11:00:00','Scheduled'),
(4,5,'2026-06-10 12:00:00','Scheduled'),
(5,6,'2026-06-11 09:00:00','Scheduled'),
(6,7,'2026-06-11 10:00:00','Scheduled'),
(7,8,'2026-06-11 11:00:00','Scheduled'),
(8,9,'2026-06-11 12:00:00','Scheduled'),
(9,10,'2026-06-12 09:00:00','Scheduled'),
(10,1,'2026-06-12 10:00:00','Scheduled');

INSERT INTO Appointments
(PatientID, DoctorID, AppointmentDate, Status)
VALUES
(1,1,'2026-06-01 09:00:00','Completed'),
(2,2,'2026-06-01 10:00:00','Completed'),
(3,3,'2026-06-01 11:00:00','Completed'),
(4,4,'2026-06-01 12:00:00','Completed'),
(5,5,'2026-06-02 09:00:00','Completed'),
(6,6,'2026-06-02 10:00:00','Completed'),
(7,7,'2026-06-02 11:00:00','Completed'),
(8,8,'2026-06-02 12:00:00','Completed'),
(9,9,'2026-06-03 09:00:00','Completed'),
(10,10,'2026-06-03 10:00:00','Completed'),

(11,1,'2026-06-03 11:00:00','Completed'),
(12,2,'2026-06-03 12:00:00','Completed'),
(13,3,'2026-06-04 09:00:00','Completed'),
(14,4,'2026-06-04 10:00:00','Completed'),
(15,5,'2026-06-04 11:00:00','Completed'),
(16,6,'2026-06-04 12:00:00','Completed'),
(17,7,'2026-06-05 09:00:00','Completed'),
(18,8,'2026-06-05 10:00:00','Completed'),
(19,9,'2026-06-05 11:00:00','Completed'),
(20,10,'2026-06-05 12:00:00','Completed'),

(1,2,'2026-06-10 09:00:00','Scheduled'),
(2,3,'2026-06-10 10:00:00','Scheduled'),
(3,4,'2026-06-10 11:00:00','Scheduled'),
(4,5,'2026-06-10 12:00:00','Scheduled'),
(5,6,'2026-06-11 09:00:00','Scheduled'),
(6,7,'2026-06-11 10:00:00','Scheduled'),
(7,8,'2026-06-11 11:00:00','Scheduled'),
(8,9,'2026-06-11 12:00:00','Scheduled'),
(9,10,'2026-06-12 09:00:00','Scheduled'),
(10,1,'2026-06-12 10:00:00','Scheduled');

INSERT INTO Prescriptions
(AppointmentID, Medicine, Dosage, Instructions)
VALUES
(1,'Aspirin','100mg','Take once daily'),
(2,'Ibuprofen','200mg','After meals'),
(3,'Paracetamol','500mg','Twice daily'),
(4,'Amoxicillin','250mg','For 5 days'),
(5,'Cetirizine','10mg','At night'),
(6,'Vitamin D','1000 IU','Daily'),
(7,'Metformin','500mg','Before breakfast'),
(8,'Omeprazole','20mg','Before meals'),
(9,'Azithromycin','500mg','For 3 days'),
(10,'Atorvastatin','10mg','At bedtime'),

(11,'Aspirin','100mg','Take once daily'),
(12,'Ibuprofen','200mg','After meals'),
(13,'Paracetamol','500mg','Twice daily'),
(14,'Amoxicillin','250mg','For 5 days'),
(15,'Cetirizine','10mg','At night'),
(16,'Vitamin D','1000 IU','Daily'),
(17,'Metformin','500mg','Before breakfast'),
(18,'Omeprazole','20mg','Before meals'),
(19,'Azithromycin','500mg','For 3 days'),
(20,'Atorvastatin','10mg','At bedtime');


INSERT INTO Bills
(AppointmentID, Amount, PaymentStatus, BillDate)
VALUES
(1,120.00,'Paid','2026-06-01'),
(2,150.00,'Paid','2026-06-01'),
(3,180.00,'Paid','2026-06-01'),
(4,140.00,'Paid','2026-06-01'),
(5,200.00,'Paid','2026-06-02'),
(6,160.00,'Paid','2026-06-02'),
(7,170.00,'Paid','2026-06-02'),
(8,130.00,'Paid','2026-06-02'),
(9,210.00,'Paid','2026-06-03'),
(10,190.00,'Paid','2026-06-03'),

(11,120.00,'Unpaid','2026-06-03'),
(12,150.00,'Unpaid','2026-06-03'),
(13,180.00,'Unpaid','2026-06-04'),
(14,140.00,'Unpaid','2026-06-04'),
(15,200.00,'Unpaid','2026-06-04'),
(16,160.00,'Unpaid','2026-06-04'),
(17,170.00,'Unpaid','2026-06-05'),
(18,130.00,'Unpaid','2026-06-05'),
(19,210.00,'Unpaid','2026-06-05'),
(20,190.00,'Unpaid','2026-06-05');


INSERT INTO Users
(Username, Password, Role)
VALUES
('admin','admin123','Administrator'),
('reception1','recep123','Receptionist'),
('doctor1','doctor123','Doctor');