package question2;
import java.util.*;
class Employee
{
    private int id;
    private String name;
    private String designation;
    private double salary;

    public Employee(int i , String n , String d , double sal)
    {
        this.id = i ;
        this.name = n;
        this.designation = d;
        this.salary = sal;
    }

    public void setId(int i)
    {
        this.id=i;
    }
    public void setName(String n)
    {
        this.name = n ;
    }
    public void setDesignation(String d)
    {
        this.designation = d;
    }
    public void setSalary(double sal)
    {
        if(sal < 0 ){
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        this.salary = sal;
    }
    public String getName()
    {
        return this.name;
    }
    public String getDesignation()
    {
        return this.designation;
    }
    public double getSalary()
    {
        return this.salary;
    }
    @Override
    public String toString()
    {
        return "Employee " + "ID : "+id+
        "Name : "+name + "Designation : "+designation +
        "Salary : "+salary;
    }
}
class Company
{
    private String companyName;
    private Employee[] employees;
    private int numEmployees;

    public Company(String cn , Employee[] emps , int n)
    {
        this.companyName = cn;
        this.employees = emps;
        this.numEmployees = n; 
    }
    public double getAverageSalary()
    {
        double avg;
        double sum = 0 ;
        for(int i = 0 ; i < employees.length ; i++)
        {
            sum = sum + employees[i].getSalary();
        }
        avg = sum / employees.length;
        return avg;
    }
    public double getMaxSalary()
    {
        double maxSal = Integer.MIN_VALUE ;
        for (int i = 0 ; i < employees.length ;i++)
        {
            if (employees[i].getSalary() > maxSal) maxSal = employees[i].getSalary();
        }
        return maxSal;
    }
    public Employee[] getEmployeesByDesignation( String designation)
    {
        Employee[] ans = new Employee[employees.length];
        int count = 0 ; 
        for (int i = 0 ; i < employees.length ;i++)
        {
            if(employees[i].getDesignation().equalsIgnoreCase(designation))
            ans[count++] = employees[i];
        }
        return ans;
    }
}
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        // id name designation salary
        System.out.print("\nEnter company Name : ");
        String name = sc.nextLine();
        System.out.print("\nEnter number of employees : ");
        int num = sc.nextInt();
        int no = 1 ;
        Employee[] emps = new Employee[num];
        for(int i = 0 ; i < num ; i++)
        {
            
            System.out.println("\n -------------- " + "Employee " + no++ + " -------------- ");
            System.out.print("\nEnter ID : ");
            int id = sc.nextInt();
            sc.nextLine(); // nextInt() consumes new line hence a sc.nextLine() necessary after nextInt() or nextDouble() if its nextLine() not For String and not after the final input 
            System.out.print("\nEnter Name : ");
            String ename = sc.nextLine(); 
            System.out.print("\nEnter Designation : ");
            String desig = sc.nextLine() ;
            System.out.print("\nEnter Salary : ");
            double sal = sc.nextDouble();
            sc.nextLine();
            emps[i] = new Employee(id, ename, desig, sal);
        }
        Company com = new Company(name, emps, num);
        System.out.println("Enter Designation to be searched ? ");
        String de = sc.nextLine();
        // Output 
        System.out.println( " Average Salary : " + com.getAverageSalary() );
        System.out.println( " Max Salary : " + com.getMaxSalary() );
        
        for (int i = 0 ; i < emps.length ;i++)
        {
            if (emps[i].getDesignation().equalsIgnoreCase(de))
            {
                System.out.println(emps[i]);
            }
        }
    }
}
