import java.time.LocalDate;
import java.time.LocalTime;

public record Appointment(
        int appointmentId,
        Patient patient,
        Doctor doctor,
        LocalDate appointmentDate,
        LocalTime appointmentTime,
        int fee,
        AppointmentStatus status
) {
    // Records are immutable, so create an updated
    // appointment when cancelling.
    public Appointment withStatus(AppointmentStatus newStatus) {
        return new Appointment(
                appointmentId,
                patient,
                doctor,
                appointmentDate,
                appointmentTime,
                fee,
                newStatus
        );
    }
}