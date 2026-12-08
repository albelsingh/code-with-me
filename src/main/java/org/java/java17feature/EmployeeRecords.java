package org.java.java17feature;

public record EmployeeRecords(int id, String name, int age, double salary) {
    public EmployeeRecords {
        if (age < 0)
            throw new IllegalArgumentException("Age cannot be negative");
    }
}

/**
 * Records in Java are immutable data classes used to represent plain data with minimal boilerplate code.
 */
class RecordsDemo {
    public static void main(String[] args) {
        EmployeeRecords emp1 = new EmployeeRecords(101, "John Doe", 25, 75000.50);
        EmployeeRecords emp2 = new EmployeeRecords(102, "Jane Smith", 26, 82000.75);

        System.out.println("Employee 1 ID: " + emp1.id());
        System.out.println("Employee 1 Name: " + emp1.name());
        System.out.println("Employee 1 age: " + emp1.age());
        System.out.println("Employee 1 Salary: " + emp1.salary());

        System.out.println("Employee 2 ID: " + emp2.id());
        System.out.println("Employee 2 Name: " + emp2.name());
        System.out.println("Employee 2 age: " + emp2.age());
        System.out.println("Employee 2 Salary: " + emp2.salary());
//Before 17
        int day = 2;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2, 3:
                System.out.println("Tuesday");
                break;
            default:
                System.out.println("Invalid");
        }
        //After 17
        String result = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            default -> "Invalid";
        };
        System.out.println(result);
        //Yield
        /**
         * yield is used to return a value from a switch expression
         * (especially when the case has multiple statements / a block)
         * But ❗ when a case needs more than one statement, arrow (->) alone is not enough.
         * 👉 That’s where yield is used.
         */
        int marks = 85;

        String grade = switch (marks / 10) {
            case 9, 10 -> "A";
            case 8 -> {
                System.out.println("Very good");
                yield "B";
            }
            case 7 -> {
                System.out.println("Good");
                yield "C";
            }
            default -> "Fail";
        };
        System.out.println("Grade: " + grade);


    }
}
