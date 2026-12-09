import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ManagementSystem system = new ManagementSystem();

        try (Scanner sc = new Scanner(System.in)) {

            boolean running = true;

            while (running) {

                System.out.println("""

                        =====================================
                        HOSPITAL APPOINTMENT MANAGEMENT
                        =====================================
                        1. Display All Doctors
                        2. Search Doctor By Specialization
                        3. Search Patient By ID
                        4. Book Appointment
                        5. Display All Appointments
                        6. Search Appointment By ID
                        7. Cancel Appointment
                        8. Display Today's Appointments
                        9. Generate Hospital Report
                        10. Generate Async Report
                        11. Exit
                        12. Filter Doctors Above Rs.600
                        13. Sort Doctors By Consultation Fee
                        =====================================
                        """);

                int choice = readInt(sc, "Enter Your Choice: ");

                switch (choice) {

                    case 1 -> system.displayDoctors();

                    case 2 -> {

                        System.out.print("Enter Specialization: ");

                        String specialization = sc.nextLine();

                        system.searchDoctor(specialization);
                    }

                    case 3 -> {

                        int id = readInt(sc, "Enter Patient ID: ");

                        system.searchPatientById(id);
                    }

                    case 4 -> {

                        System.out.println("\n========== BOOK APPOINTMENT ==========");

                        int patientId =
                                readInt(sc, "Enter Patient ID: ");

                        int doctorId =
                                readInt(sc, "Enter Doctor ID: ");

                        System.out.print("Enter Date (yyyy-MM-dd): ");
                        String date = sc.nextLine();

                        System.out.print("Enter Time (HH:mm): ");
                        String time = sc.nextLine();

                        BookingResult result = system.bookAppointment(
                                patientId,
                                doctorId,
                                date,
                                time
                        );

                        system.printBookingResult(result);
                    }

                    case 5 -> system.displayAppointments();

                    case 6 -> {

                        int id = readInt(sc, "Enter Appointment ID: ");

                        system.searchAppointmentById(id);
                    }

                    case 7 -> {

                        int id = readInt(sc, "Enter Appointment ID: ");

                        system.cancelAppointment(id);
                    }

                    case 8 -> system.displayTodaysAppointments();

                    case 9 -> system.generateHospitalReport();

                    case 10 -> system.generateAsyncReport();

                    case 11 -> {

                        running = false;

                        System.out.println(
                                "Thank you for using Hospital Management System!"
                        );
                    }

                    case 12 -> system.searchAbove(600);

                    case 13 -> system.sortDoctorsByFee();

                    default -> System.out.println("Invalid choice!");
                }
            }
        }
    }

    // Safely read integer input
    private static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().strip();

            try {

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid integer!");
            }
        }
    }
}