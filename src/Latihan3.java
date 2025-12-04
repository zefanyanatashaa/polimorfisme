import java.util.List;
import java.util.ArrayList;

interface Payable {
    double pay();
}

class Employee implements Payable {
    double salary;

    Employee(double salary) {
        this.salary = salary;
    }

    @Override
    public double pay() {
        return salary;
    }
}

class Contractor implements Payable {
    double hourlyRate;
    int hours;

    Contractor(double hourlyRate, int hours) {
        this.hourlyRate = hourlyRate;
        this.hours = hours;
    }

    @Override
    public double pay() {
        return hourlyRate * hours;
    }
}

public class Latihan3 {
    public static void main(String[] args) {
        List<Payable> payables = new ArrayList<>();

        payables.add(new Employee(5000000));
        payables.add(new Contractor(100000, 25));
        payables.add(new Employee(7000000));

        double total = 0;
        for (Payable p : payables) {
            total += p.pay(); // polymorphism
        }

        System.out.println("Total payment = " + total);
    }
}
