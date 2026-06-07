USE HospitalManagementDB;

DELIMITER $$

CREATE PROCEDURE BookAppointmentTransaction(
    IN p_PatientID INT,
    IN p_DoctorID INT,
    IN p_AppointmentDate DATETIME,
    IN p_Amount DECIMAL(10,2)
)
BEGIN

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
    END;

    START TRANSACTION;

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

    INSERT INTO Bills
    (
        AppointmentID,
        Amount,
        PaymentStatus,
        BillDate
    )
    VALUES
    (
        LAST_INSERT_ID(),
        p_Amount,
        'Unpaid',
        CURDATE()
    );

    COMMIT;

END$$

DELIMITER ;

-- call the transaction

CALL BookAppointmentTransaction(
    4,
    2,
    '2027-10-10 09:00:00',
    200.00
);

-- check latest appointment

SELECT *
FROM Appointments
ORDER BY AppointmentID DESC
LIMIT 5;

-- check latest bill
SELECT *
FROM Bills
ORDER BY BillID DESC
LIMIT 5;

-- Appointment Booking Transaction
-- Purpose : To ensure that appointment creation and bill generation occur together as a single atomic operation.
-- 1. Start Transaction
-- 2. Insert Appointment
-- 3. Generate Bill
-- 4. Commit Transaction
-- 5. Rollback on Failure

-- ACID Properties

-- A - Atomicity
-- C - Consistency
-- I - Isolation
-- D - Durability