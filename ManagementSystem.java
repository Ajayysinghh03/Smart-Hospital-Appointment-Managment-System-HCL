import java.util.*;
import java.util.stream.Collectors;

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
}