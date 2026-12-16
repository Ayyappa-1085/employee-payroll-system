class Department {
    int id;
    String name;
    String location;

    public Department(int id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public void displayDept() {
        System.out.println(this.name + " " + this.id + " " + this.location);
    }
}

class Employee {
    int id;
    String name;
    double baseSalary;
    Department department;

    public Employee(int id, String name, double baseSalary, Department department) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        this.department = department;
    }

    public Employee(int id, String name, Department department) {
        this(id, name, 40000.0, department);
    }

    public void hike(double percentage) {
        this.baseSalary += this.baseSalary * (percentage / 100);
    }
    public void changeField(Department department){
        this.department=department;
    }

    public void details() {
        System.out.println(this.id + " " + this.name + " " + " " + this.baseSalary + " ");
        if(this.department!=null) this.department.displayDept();
        else System.out.println("Department not Assigned");
    }
}

public class Main {
    public static void main(String[] args) {
        Department dpt = new Department(101, "SE", "Hyderabad");
        Department dpt1 = new Department(102, "Ai", "Chennai");

        Employee emp1 = new Employee(1, "Shyam", dpt);
        Employee emp2 = new Employee(2, "ganesh", dpt1);
        emp1.details();
        emp2.hike(25);
        emp2.details();
        emp2.changeField(null);
        emp2.details();
    }
}