USE HospitalManagementDB;

DELIMITER $$

CREATE TRIGGER PreventPastAppointments
BEFORE INSERT ON Appointments
FOR EACH ROW
BEGIN
    IF NEW.AppointmentDate < NOW() THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Appointment cannot be scheduled in the past';
    END IF;
END$$

DELIMITER ;

-- below is valid appointment to test trigger
INSERT INTO Appointments
(PatientID, DoctorID, AppointmentDate, Status)
VALUES
(1,1,'2026-12-20 10:00:00','Scheduled');

-- below is invalid input to test the trigger

INSERT INTO Appointments
(PatientID, DoctorID, AppointmentDate, Status)
VALUES
(1,1,'2024-01-01 10:00:00','Scheduled');