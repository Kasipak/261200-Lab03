
// 680610735 กสิภาคย์ นวลแปง

public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;       // Height in centimeters
    private double weight;       // Weight in kilograms
    private String bloodGroup;
    private String phoneNumber;

    // Validate name length
    private boolean validateNameLength(String name) {
        return name != null && !name.trim().isEmpty()
                && name.length() <= 30;
    }

    // Constructor with 5 parameters
    public Patient(int id, String name, int birthYear,
                   double height, double weight) {
        this(id, name, birthYear, height, weight,
                "Unknown", "Unknown");
    }

    // Constructor with 7 parameters
    public Patient(int id, String name, int birthYear,
                   double height, double weight,
                   String bloodGroup, String phoneNumber) {

        this.id = id;

        if (validateNameLength(name))
            this.name = name;
        else
            this.name = "Unknown";

        if (birthYear >= 1900 && birthYear <= 2006)
            this.birthYear = birthYear;
        else
            this.birthYear = 2006;

        if (30 <= height && height <= 300)
            this.height = height;
        else
            this.height = 160;

        if (0.5 <= weight && weight <= 500)
            this.weight = weight;
        else
            this.weight = 50;

        // Validate blood group
        if (bloodGroup != null &&
                bloodGroup.matches("(?i)(A|B|AB|O)[+-]?"))
            this.bloodGroup = bloodGroup.toUpperCase();
        else
            this.bloodGroup = "Unknown";

        // Validate phone number
        if (phoneNumber != null &&
                phoneNumber.matches("[0-9-]{7,15}"))
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "Unknown";
    }

    // Default constructor
    public Patient() {
        this(999, "Unknown", 2006, 160, 60,
                "Unknown", "Unknown");
    }

    // Getter methods
    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    // Calculate age
    public int getAge(int currentYear) {
        if (currentYear >= birthYear)
            return currentYear - birthYear;

        return -1;
    }

    // Calculate BMI
    public double getBMI() {
        double heightInMeters = height / 100.0;

        return weight / (heightInMeters * heightInMeters);
    }

    // Display patient details
    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber + "\n" +
                "Patient BMI: " + String.format("%.2f", getBMI());
    }
}
