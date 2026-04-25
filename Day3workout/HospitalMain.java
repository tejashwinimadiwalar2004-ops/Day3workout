// Abstract class
abstract class Patient {

    int patientId;
    String name;

    // Constructor
    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    // Abstract method
    abstract double calculateBill();
}

// InPatient class
class InPatient extends Patient {

    int numberOfDays;
    double chargePerDay;

    InPatient(int patientId, String name, int numberOfDays, double chargePerDay) {
        super(patientId, name);
        this.numberOfDays = numberOfDays;
        this.chargePerDay = chargePerDay;
    }

    @Override
    double calculateBill() {
        return numberOfDays * chargePerDay;   // Bill based on days stayed
    }
}

// OutPatient class
class OutPatient extends Patient {

    double consultationFee;

    OutPatient(int patientId, String name, double consultationFee) {
        super(patientId, name);
        this.consultationFee = consultationFee;
    }

    @Override
    double calculateBill() {
        return consultationFee;   // Only consultation fee
    }
}

// Main class
public class HospitalMain {
    public static void main(String[] args) {

        // Polymorphism
        Patient p1 = new InPatient(101, "Teja", 5, 2000);
        Patient p2 = new OutPatient(102, "Ravi", 500);

        System.out.println("InPatient Bill: ₹" + p1.calculateBill());
        System.out.println("OutPatient Bill: ₹" + p2.calculateBill());
    }
}