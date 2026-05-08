class Employee {
    float salary = 40000;

    void work() {
        System.out.println("Employee is performing general duties and marking attendance.");
    }
}


class Programmer extends Employee {
    int bonus = 10000;

    void coding() {
        System.out.println("Programmer is writing and debugging Java code.");
    }
}

public class Inheritance {
    public static void main(String args[]) {
        Programmer p = new Programmer();

        System.out.println("=== Employee Management System (Single Inheritance) ===");

        System.out.println("Base Salary: " + p.salary);
        p.work();

        System.out.println("Bonus Amount: " + p.bonus);
        p.coding();

        float totalEarnings = p.salary + p.bonus;
        System.out.println("-------------------------------------------------------");
        System.out.println("Total Monthly Earnings: " + totalEarnings);
        System.out.println("=======================================================");
    }
}