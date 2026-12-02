package module;
import java.util.Scanner;
public class Doctor {

    private int doctorId;
    private String doctorName;
    private String specialization;
    private boolean availability;
    private int assignedPatientId;

    public Doctor(int doctorId,
                  String doctorName,
                  String specialization) {

        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;

        availability = true;
        assignedPatientId = 0;
    }

    public void addDoctor() {

        System.out.println(
                "Doctor selected successfully."
        );
    }

    public void assignDoctor(int patientId) {

        if (availability) {

            assignedPatientId = patientId;
            availability = false;

            System.out.println(
                    doctorName +
                    " assigned successfully to patient "
                    + patientId
            );

        } else {

            System.out.println(
                    "Doctor is currently unavailable."
            );
        }
    }

    public void updateAvailability(boolean availability) {

        this.availability = availability;

        System.out.println(
                "Doctor availability updated."
        );
    }

    public void displayDoctor() {

        System.out.println("\n------------------------------");
        System.out.println(
                "Doctor ID        : " + doctorId
        );
        System.out.println(
                "Doctor Name      : " + doctorName
        );
        System.out.println(
                "Specialization   : " + specialization
        );
        System.out.println(
                "Available        : " + availability
        );

        if (assignedPatientId != 0) {

            System.out.println(
                    "Assigned Patient : "
                    + assignedPatientId
            );

        } else {

            System.out.println(
                    "Assigned Patient : None"
            );
        }

        System.out.println("------------------------------");
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public boolean isAvailable() {
        return availability;
    }

    public int getAssignedPatientId() {
        return assignedPatientId;
    }
    public void releaseDoctor(int patientId) {
        if (assignedPatientId == patientId) {
            assignedPatientId = 0;
            availability = true;

            System.out.println("Doctor released successfully.");
        }
    }
}