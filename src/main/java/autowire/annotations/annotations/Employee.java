package autowire.annotations.annotations;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("employee")
public class Employee {
    @Value("#{100}")
    private int empno;
    @Value("John")
    private String efirstname;
    @Value("#{10000}")
    private double salary;
    @Value("Smith")
    private String elastname;

    public int getEmpno() {
        return empno;
    }

    public void setEmpno(int empno) {
        this.empno = empno;
    }

    public String getEfirstname() {
        return efirstname;
    }

    public void setEfirstname(String efirstname) {
        this.efirstname = efirstname;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getElastname() {
        return elastname;
    }

    public void setElastname(String elastname) {
        this.elastname = elastname;
    }
    public String toString(){
        return "Emp num :"+empno+","+"Emp first Name : "+efirstname+","+"Emp Salary : "+salary+","+"Emp last name"+elastname;
    }
}
