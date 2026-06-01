USE HospitalManagementDB;

DELIMITER $$

CREATE PROCEDURE BookAppointment(
    IN p_PatientID INT,
    IN p_DoctorID INT,
    IN p_AppointmentDate DATETIME
)
BEGIN

    IF p_AppointmentDate < NOW() THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Appointment date cannot be in the past';

    ELSE

        INSERT INTO Appointments
        (
            PatientID,
            DoctorID,
            AppointmentDate,
            Status
        )
        VALUES
        (
            p_PatientID,
            p_DoctorID,
            p_AppointmentDate,
            'Scheduled'
        );

    END IF;

END$$

DELIMITER ;

-- verify procedure exists

SHOW PROCEDURE STATUS
WHERE Db = 'HospitalManagementDB';

-- Test the valid Procedure
CALL BookAppointment(
    5,
    3,
    '2027-03-15 14:00:00'
);

-- Test the invalid procedure

CALL BookAppointment(
    1,
    1,
    '2024-01-01 10:00:00'
);
