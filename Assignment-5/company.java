package week2_assignments;

public class company {
    public static void main(String[] args) {
        employee[] employees = new employee[6];
        employees[0] = new employee("Satish", 101, 55000, "Bengaluru");
        employees[1] = new employee("Ravi", 102, 48000, "Chennai");
        employees[2] = new employee("Priya", 103, 60000, "Bengaluru");
        employees[3] = new employee("Anita", 104, 47000, "Chennai");
        employees[4] = new employee("Kiran", 105, 53000, "Hyderabad");
        employees[5] = new employee("Deepa", 106, 51000, "Bengaluru");
        double maxSalary = 0;
        String topEmpName = "";
        int topEmpId = 0;
        for (employee emp : employees) {
            if (emp.location=="Bengaluru" && emp.salary > maxSalary) {
                maxSalary = emp.salary;
                topEmpName = emp.empName;
                topEmpId = emp.empId;
            }
        }
        System.out.println(topEmpName + " has highest salary of Rs. " + (int)maxSalary + " in Bengaluru");
        int chennaiCount = 0;
        for (employee emp : employees) {
            if (emp.location=="Chennai") {
                chennaiCount++;
            }
        }
        System.out.println("There are " + chennaiCount + " employees working in Chennai.");
    }
}
