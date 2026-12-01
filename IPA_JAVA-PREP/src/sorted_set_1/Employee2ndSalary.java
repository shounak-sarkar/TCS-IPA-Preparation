package sorted_set_1;

import java.util.Scanner;

class Employee {
    private int employeeId;
    private String employeeName;
    private int age;
    private char gender;
    private double salary;

    public Employee(int employeeId, String employeeName, int age, char gender, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.age = age;
        this.gender = gender;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

public class Employee2ndSalary {
    Employee emp;

    public static Employee getEmployeeWithSecondLowestSalary(Employee[] employees) {
        // employeeId#employeeName
        if (employees == null || employees.length < 2)
            return null;
        // copy array to avoid modifying original
        Employee[] sorted = employees.clone();

        // sorting the sorted array based on salary
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - i - 1; j++) {
                if (sorted[j].getSalary() > sorted[j + 1].getSalary()) {
                    // Swap employees
                    Employee temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        double lowest = sorted[0].getSalary();
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i].getSalary() > lowest) {
                return sorted[i]; // first salary greater than lowest = 2nd lowest
            }
        }
        return null; // all salaries are the same
    }

    /*
     * countEmployeesBasedOnAge(Employee[] employees, int age)
     * Logic: Returns the count of employees whose age matches the provided
     * parameter.
     * Constraint: If no match is found, return 0.
     * 
     */
    public static int countEmployeesBasedOnAge(Employee[] employees, int age) {
        int count = 0;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i].getAge() == age) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nE = sc.nextInt();
        Employee[] emps = new Employee[nE] ;
        for(int i = 0 ; i < nE ;i++)
        {
            int employeeId=sc.nextInt();
            String employeeName = sc.next();
            int age = sc.nextInt();
            char gender = sc.next().charAt(0);
            double salary = sc.nextDouble();
            emps[i] = new Employee(employeeId, employeeName, age, gender, salary);
        }
        int targetAge = sc.nextInt();
        //find the employee with the second lowest salary
        Employee low = getEmployeeWithSecondLowestSalary(emps);
        if (low == null) {
            System.out.println("Null");
        } else {
            System.out.println(low.getEmployeeId() + "#" + low.getEmployeeName());
        }
        int count = countEmployeesBasedOnAge(emps, targetAge);
        if(count > 0 )
        {
            System.out.println(count);
        }else{
            System.out.println();
        }
        sc.close();    
    }
}
