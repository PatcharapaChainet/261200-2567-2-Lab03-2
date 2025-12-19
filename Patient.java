public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private long phoneNumber;

    public Patient(int id, String name, int birthYear, double height, double weight,String bloodGroup, long phoneNumber) {
        if(id > 0) {
            this.id = id;
        }
        else {
            this.id = 0;}
            this.name = name;
        if(birthYear > 0) {
            this.birthYear = birthYear;
        }
        else {
            this.birthYear = 0; }
        if(height > 0) {
            this.height = height;
        }
        else {
            this.height = 0; }
        if(weight > 0) {
            this.weight = weight;
        }
        else {
            this.weight = 0; }

        if(bloodGroup == "A" || bloodGroup =="a" || bloodGroup == "B" || bloodGroup == "b" || bloodGroup == "AB" || bloodGroup == "ab" || bloodGroup == "Ab" || bloodGroup == "aB" || bloodGroup == "O" || bloodGroup == "o") {
            this.bloodGroup = bloodGroup;
        } else {
            this.bloodGroup = " XXX";
        }
        if(phoneNumber > 0) {
            this.phoneNumber = phoneNumber;
        } else {
            this.phoneNumber = 0;
        }
    } public int getid() {
        return this.id;


    } public String getname() {
        return this.name;

    } public int getbirthYear() {
        return this.birthYear;

    } public double getHeight() {
        return this.height;

    } public double getWeight() {
        return this.weight;

    } public int getAge(int currentYear) {
        if (currentYear - this.birthYear > 0)
        {
            return currentYear - this.birthYear;
    }
        else {
            return 0;
        }
    } public String getBloodGroup() {
        return this.bloodGroup;

    }public long getPhoneNumber() {
        return this.phoneNumber;
    }
    public void displayDetails(int currentYear) {
        System.out.println("Patient Name: " + this.name);
        System.out.println("Patient ID:" + this.id);
        System.out.println("Patient Age: " + getAge(currentYear));
        System.out.println("Patient Height (cm): " + this.height);
        System.out.println("Patient Weight (kg): " + this.weight);
        System.out.println("Patient bloodGroup:" + this.bloodGroup);
        System.out.println("Patient phoneNumber:" + this.phoneNumber);
        System.out.printf("Patient BMI: %.2f%n", getBMI());

    }public double getBMI() {
        if (height == 0 || weight == 0) {
            return 0.0;
        }else {
        double heightInMeter = height / 100.0;
        return (weight / (heightInMeter * heightInMeter));
    }
    }
}



