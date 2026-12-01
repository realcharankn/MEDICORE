package module;
import java.util.Scanner;
public class EmergencyPatient {
    private int patientId;
    private String patientName;
    private int age;
    private String gender;
    private String bloodGroup;
    private long mobileNumber;
    public EmergencyPatient(int patientId, String patientName,
                            int age, String gender,
                            String bloodGroup,
                            long mobileNumber) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.mobileNumber = mobileNumber;
    }
    public void registerPatient() {
        System.out.println("Patient registered successfully.");
    }
    public void updatePatient(String patientName,
                              int age,
                              long mobileNumber) {
        this.patientName = patientName;
        this.age = age;
        this.mobileNumber = mobileNumber;
        System.out.println(
                "Patient details updated successfully."
        );
    }
    public void displayPatient() {
        System.out.println("\n------------------------------");
        System.out.println("Patient ID    : " + patientId);
        System.out.println("Name          : " + patientName);
        System.out.println("Age           : " + age);
        System.out.println("Gender        : " + gender);
        System.out.println("Blood Group   : " + bloodGroup);
        System.out.println("Mobile Number : " + mobileNumber);
        System.out.println("------------------------------");
    }
    public int getPatientId() {
        return patientId;
    }
    public String getPatientName() {
        return patientName;
    }
    public int getAge() {
        return age;
    }
    public String getGender() {
        return gender;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public long getMobileNumber() {
        return mobileNumber;
    }
    public static void main(String[]args) {
    	EmergencyPatient p2 = new EmergencyPatient(225, "Arjun", 19, "Male", "B+", 987654321);
    	p2.registerPatient();
    	p2.displayPatient();
    	p2.updatePatient("Arjun Kumar", 20, 987654321);
    	p2.displayPatient();
    	System.out.println(p2.getPatientId());
    }
}