-- Query 1: Patient Appointment Details

SELECT
    a.AppointmentID,
    CONCAT(p.FirstName, ' ', p.LastName) AS PatientName,
    CONCAT(d.FirstName, ' ', d.LastName) AS DoctorName,
    a.AppointmentDate,
    a.Status
FROM Appointments a
JOIN Patients p
    ON a.PatientID = p.PatientID
JOIN Doctors d
    ON a.DoctorID = d.DoctorID;
    
-- Query 2: Doctors by Department
SELECT
    d.DoctorID,
    CONCAT(d.FirstName, ' ', d.LastName) AS DoctorName,
    d.Specialization,
    dept.DepartmentName
FROM Doctors d
JOIN Departments dept
    ON d.DepartmentID = dept.DepartmentID;
    

-- Query 3: Patient Billing Details
SELECT
    b.BillID,
    CONCAT(p.FirstName, ' ', p.LastName) AS PatientName,
    b.Amount,
    b.PaymentStatus,
    b.BillDate
FROM Bills b
JOIN Appointments a
    ON b.AppointmentID = a.AppointmentID
JOIN Patients p
    ON a.PatientID = p.PatientID;
    
    
-- Query 4: Daily Appointment Schedule
SELECT
    DATE(a.AppointmentDate) AS AppointmentDay,
    TIME(a.AppointmentDate) AS AppointmentTime,
    CONCAT(p.FirstName, ' ', p.LastName) AS PatientName,
    CONCAT(d.FirstName, ' ', d.LastName) AS DoctorName,
    a.Status
FROM Appointments a
JOIN Patients p
    ON a.PatientID = p.PatientID
JOIN Doctors d
    ON a.DoctorID = d.DoctorID
ORDER BY a.AppointmentDate;

-- Query 5: Total Revenue Generated
SELECT
    SUM(Amount) AS TotalRevenue
FROM Bills
WHERE PaymentStatus = 'Paid';

-- Query 6: Number of Appointments Per Doctor
SELECT
    CONCAT(d.FirstName, ' ', d.LastName) AS DoctorName,
    COUNT(a.AppointmentID) AS TotalAppointments
FROM Doctors d
LEFT JOIN Appointments a
    ON d.DoctorID = a.DoctorID
GROUP BY d.DoctorID;