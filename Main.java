public static void main(String[] args) {
    int currentYear = 2025;

    Patient patient1 = new Patient(1001, "Harry Potter", 1980, 183, 80, "AB", 957859865);
    patient1.displayDetails(currentYear);

    System.out.println("-------------------------------");

    Patient invalidPatient = new Patient(1002, "Draco Malfoy", 1980, -190.0, -65.0, "P", -2);
    invalidPatient.displayDetails(currentYear);

    System.out.println("-------------------------------");

    Patient Patient2 = new Patient(1003, "Ronald Weasley", 1980, 170.0, 65.0, "o", 1);
    Patient2.displayDetails(currentYear);

    System.out.println("-------------------------------");
}