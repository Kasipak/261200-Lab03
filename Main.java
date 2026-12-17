
public class Main {
    public static void main(String[] args) {

        // Create a patient using the 7-parameter constructor
        Patient patient = new Patient(
                1001,
                "John Doe",
                1978,
                175.5,
                78.0,
                "A",
                "123-456-7890"
        );

        // Display patient information
        System.out.println("===== Patient Information =====");

        System.out.println("Patient ID: " + patient.getId());
        System.out.println("Patient Name: " + patient.getName());
        System.out.println("Birth Year: " + patient.getBirthYear());
        System.out.println("Height: " + patient.getHeight() + " cm");
        System.out.println("Weight: " + patient.getWeight() + " kg");
        System.out.println("Blood Group: " + patient.getBloodGroup());
        System.out.println("Phone Number: " + patient.getPhoneNumber());

        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());

        System.out.println("Patient Age: " + patient.getAge(2026));
    }
}
