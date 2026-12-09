import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Optional;
import java.util.Comparator;

public class ManagementSystem {

    private final List<Doctor> doctors = new ArrayList<>(List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    ));

    // Sample patients: the problem statement does not
    // provide a predefined patient list.
    private final Map<Integer, Patient> patients = Map.of(
            201, new Patient(201, "Rahul"),
            202, new Patient(202, "Priya"),
            203, new Patient(203, "Amit"),
            204, new Patient(204, "Neha"),
            205, new Patient(205, "Karan")
    );

    private final List<Appointment> appointments = new ArrayList<>();

    private int nextAppointmentId = 5001;

    // 1. Display all doctors
    public void displayDoctors() {

        doctors.forEach(System.out::println);

    }

    // 2. Search doctors by specialization
    public void searchDoctor(String specialization) {

        if (specialization == null || specialization.isBlank()) {
            System.out.println("Invalid specialization!");
            return;
        }

        String search = specialization.strip();

        List<Doctor> result = doctors.stream()
                .filter(d -> d.specialization().equalsIgnoreCase(search))
                .toList();

        if (result.isEmpty()) {
            System.out.println("No doctor found!");
        } else {
            result.forEach(System.out::println);
        }
    }

    // 3. Search patient by ID
    public Optional<Patient> findPatientById(int patientId) {

        return Optional.ofNullable(patients.get(patientId));

    }

    public void searchPatientById(int patientId) {

        findPatientById(patientId).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Patient not found!")
        );

    }

    // 4. Search doctors with fee above a given amount
    public void searchAbove(int fee) {

        doctors.stream()
                .filter(d -> d.fee() > fee)
                .forEach(System.out::println);

    }

    // 5. Sort doctors by consultation fee
    public void sortDoctorsByFee() {

        doctors.stream()
                .sorted(Comparator.comparingInt(Doctor::fee))
                .forEach(System.out::println);

    }

    // Find doctor by ID - useful for appointment booking
    public Optional<Doctor> findDoctorById(int doctorId) {

        return doctors.stream()
                .filter(d -> d.id() == doctorId)
                .findFirst();

    }

    public BookingResult bookAppointment(
            int patientId,
            int doctorId,
            String dateInput,
            String timeInput) {

        // Step 1: Find patient
        Optional<Patient> patientOpt = findPatientById(patientId);

        if (patientOpt.isEmpty()) {
            return new BookingResult.Failure("Invalid Patient ID!");
        }

        // Step 2: Find doctor
        Optional<Doctor> doctorOpt = findDoctorById(doctorId);

        if (doctorOpt.isEmpty()) {
            return new BookingResult.Failure("Invalid Doctor ID!");
        }

        // Step 3: Validate input strings
        if (dateInput == null || dateInput.isBlank()
                || timeInput == null || timeInput.isBlank()) {

            return new BookingResult.Failure(
                    "Date and time cannot be blank!"
            );
        }

        LocalDate date;
        LocalTime time;

        // Step 4: Parse date
        try {
            date = LocalDate.parse(dateInput.strip());
        } catch (DateTimeParseException e) {
            return new BookingResult.Failure(
                    "Invalid date! Use yyyy-MM-dd format."
            );
        }

        // Step 5: Parse time
        try {
            time = LocalTime.parse(timeInput.strip());
        } catch (DateTimeParseException e) {
            return new BookingResult.Failure(
                    "Invalid time! Use HH:mm format."
            );
        }

        // Step 6: Prevent past-date bookings
        if (date.isBefore(LocalDate.now())) {
            return new BookingResult.Failure(
                    "Cannot book an appointment in the past!"
            );
        }

        Doctor doctor = doctorOpt.get();
        Patient patient = patientOpt.get();

        // Step 7: Check duplicate booking
        boolean alreadyBooked = appointments.stream()
                .anyMatch(a ->
                        a.doctor().id() == doctorId
                                && a.appointmentDate().equals(date)
                                && a.appointmentTime().equals(time)
                                && a.status() == AppointmentStatus.BOOKED
                );

        if (alreadyBooked) {
            return new BookingResult.Failure(
                    "Doctor already has an appointment at this date and time!"
            );
        }

        // Step 8: Create appointment
        Appointment appointment = new Appointment(
                nextAppointmentId++,
                patient,
                doctor,
                date,
                time,
                doctor.fee(),
                AppointmentStatus.BOOKED
        );

        appointments.add(appointment);

        return new BookingResult.Success(appointment);
    }

    public void printBookingResult(BookingResult result) {

        // Pattern matching using instanceof
        if (result instanceof BookingResult.Success success) {

            System.out.println("\n========== CONFIRMATION ==========");

            printAppointment(success.appointment());

            System.out.println("Appointment booked successfully!");

        } else if (result instanceof BookingResult.Failure failure) {

            System.out.println("\nBooking Failed: " + failure.message());

        }
    }

    private void printAppointment(Appointment a) {

        String status = switch (a.status()) {
            case BOOKED -> "BOOKED";
            case CANCELLED -> "CANCELLED";
        };

        DateTimeFormatter dateFormat =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        DateTimeFormatter timeFormat =
                DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);

        System.out.println("------------------------------------");

        System.out.println("Appointment ID  : " + a.appointmentId());

        System.out.println("Patient Name    : " + a.patient().name());

        System.out.println("Doctor Name     : " + a.doctor().name());

        System.out.println("Appointment Date: " +
                a.appointmentDate().format(dateFormat));

        System.out.println("Appointment Time: " +
                a.appointmentTime().format(timeFormat));

        System.out.println("Consultation Fee: Rs." + a.fee());

        System.out.println("Status          : " + status);

        System.out.println("------------------------------------");
    }

    public void displayAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No appointments available!");
            return;
        }

        System.out.println("\n========== ALL APPOINTMENTS ==========");

        appointments.stream()
                .sorted(Comparator.comparingInt(Appointment::appointmentId))
                .forEach(this::printAppointment);
    }


    public Optional<Appointment> findAppointmentById(int id) {

        return appointments.stream()
                .filter(a -> a.appointmentId() == id)
                .findFirst();
    }

    public void searchAppointmentById(int id) {

        Optional<Appointment> result = findAppointmentById(id);

        result.ifPresentOrElse(
                this::printAppointment,
                () -> System.out.println("Appointment not found!")
        );
    }

    public void cancelAppointment(int appointmentId) {

        for (int i = 0; i < appointments.size(); i++) {

            Appointment current = appointments.get(i);

            if (current.appointmentId() == appointmentId) {

                if (current.status() == AppointmentStatus.CANCELLED) {
                    System.out.println("Appointment is already cancelled!");
                    return;
                }

                Appointment updated =
                        current.withStatus(AppointmentStatus.CANCELLED);

                appointments.set(i, updated);

                System.out.println("Appointment cancelled successfully!");
                return;
            }
        }

        System.out.println("Appointment ID not found!");
    }

    public void displayTodaysAppointments() {

        LocalDate today = LocalDate.now();

        List<Appointment> todaysAppointments = appointments.stream()
                .filter(a -> a.appointmentDate().equals(today))
                .filter(a -> a.status() == AppointmentStatus.BOOKED)
                .sorted(Comparator.comparing(Appointment::appointmentTime))
                .toList();

        if (todaysAppointments.isEmpty()) {
            System.out.println("No appointments scheduled for today!");
            return;
        }

        System.out.println("\n========== TODAY'S APPOINTMENTS ==========");

        todaysAppointments.forEach(this::printAppointment);
    }

    


}