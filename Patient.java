import java.sql.Time;
import java.util.Date;

public class Patient {
    int appointment_id;
    String name;
    String doctor_name;
    Date appointment_date;
    Time appointment_time;
    int fee;
    boolean booking_status;

    Patient(int appointment_id, String name, String doctor_name, Date appointment_date, Time appointment_time, int fee, boolean booking_status){
        this.appointment_id = appointment_id;
        this.name = name;
        this.doctor_name = doctor_name;
        this.appointment_date = appointment_date;
        this.appointment_time = appointment_time;
        this.fee = fee;
        this.booking_status = booking_status;
    }

    
}
