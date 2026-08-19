abstract class Employee {

int employeeId;
String employeeName;
double basicSalary;
Employee(int id, String name, double salary) {
employeeId = id;
employeeName = name;
basicSalary = salary;
}

abstract double calculateSalary();
void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
}
}

class PermanentEmployee extends Employee {
PermanentEmployee(int id, String name, double salary) {
super(id, name, salary);
}

double calculateSalary() {
double hra = basicSalary * 0.20;
double da = basicSalary * 0.40;
double pf = basicSalary * 0.12;

double grossSalary = basicSalary + hra + da;
double netSalary = grossSalary - pf;
return netSalary;
}
}

class ContractEmployee extends Employee {
ContractEmployee(int id, String name, double salary) {
super(id, name, salary);
}

double calculateSalary() {
double allowance = basicSalary * 0.10;
double grossSalary = basicSalary + allowance;
return grossSalary;
}
}

 class EmployeeSalary {
public static void main(String[] args) {

Employee e1;
Employee e2;

        e1 = new PermanentEmployee(101, "ritik", 30000);
        e2 = new ContractEmployee(102, "Amit", 20000);

        e1.display();
        System.out.println("Net Salary: " + e1.calculateSalary());

        System.out.println();

        e2.display();
        System.out.println("Salary: " + e2.calculateSalary());
}
}