import java.util.Random;

public class Main {

    private final static Random RANDOM = new Random();
    private final static String[] NAME = {"Марина", "Василиса", "Антонина", "Максимилиана", "Екатерина", "Анастасия", "Анна"};
    private final static String[] SURNAME = {"Вкусова", "Аншлагова", "Мерзякина", "Сорокина", "Татарская", "Ежевикина", "Терентьева"};
    private final static String[] PATRONYVIC_NAMES = {"Андреевна", "Петровна", "Робертовна", "Ивановна", "Андреевна", "Павловна", "Юрьевна"};


    private final static Employee[] EMPLOYEES = new Employee[10];

    public static void initEmployees() {
        for (int i = 0; i < EMPLOYEES.length; i++) {
            String fullName = SURNAME[RANDOM.nextInt(0, SURNAME.length)] + " " +
                    NAME[RANDOM.nextInt(0, NAME.length)] + " " +
                    PATRONYVIC_NAMES[RANDOM.nextInt(0, PATRONYVIC_NAMES.length)];
            EMPLOYEES[i] = new Employee(fullName, RANDOM.nextInt(1, 6), RANDOM.nextInt(100_000, 350_000));
        }
    }

    public static void main(String[] args) {
        initEmployees();
        print();
        System.out.println("Сумма заработной платы сотрудников: " + calculateSumOfSalaries());
        System.out.println("Сумма минимальной заработной платы сотрудников: " + findEmployeeWithMinSalary());
        System.out.println("Сумма максимальной заработной платы сотрудников: " + findEmployeeWithMaxSalary());
        System.out.println("Сумма средней заработной платы сотрудников: " + calculateAvarageOfSalaries());
        printFullnames();
    }

    public static void print() {
        for (Employee employee : EMPLOYEES) {
            System.out.println(employee);
        }
    }

    private static int calculateSumOfSalaries() {
        int sum = 0;
        for (Employee employee : EMPLOYEES) {
            sum += employee.getSalary();
        }
        return sum;
    }

    private static Employee findEmployeeWithMinSalary() {
        Employee employeeWithMinSalary = null;
        for (Employee employee : EMPLOYEES) {
            if (employeeWithMinSalary == null || employee.getSalary() < employeeWithMinSalary.getSalary()) {
                employeeWithMinSalary = employee;
            }
        }
        return employeeWithMinSalary;
    }

    private static Employee findEmployeeWithMaxSalary() {
        Employee employeeWithMaxSalary = null;
        for (Employee employee : EMPLOYEES) {
            if (employeeWithMaxSalary == null || employee.getSalary() > employeeWithMaxSalary.getSalary()) {
                employeeWithMaxSalary = employee;
            }
        }
        return employeeWithMaxSalary;

    }

    private static double calculateAvarageOfSalaries() {
        return (double) calculateSumOfSalaries() / EMPLOYEES.length;
    }

    public static void printFullnames() {
        for (Employee employee : EMPLOYEES) {
            System.out.println(employee.getFullName());
        }
    }

}