  import java.util.*;
public class EMS  {

    public static void main(String[] args) {
        List<Employee> empList = new ArrayList<>();
        populateEmp(empList);
    }

    public static void populateEmp(List<Employee> empList) {
        Employee.Department dept1 = new Employee.Department(1, "HR");
        Employee.Department dept2 = new Employee.Department(2, "IT");

        Employee e1 = new Employee(101, "Alice", 50000, dept1);
        Employee e2 = new Employee(102, "Bob", 60000, dept2);
    
        empList.add(e1);
        empList.add(e2);

    }

    public static void department(List<Employee.Department> deptList) {
        Employee.Department d1 = new Employee.Department(1, "HR");
        Employee.Department d2 = new Employee.Department(2, "IT");

        deptList.add(d1);
        deptList.add(d2);
        
    }

static class Employee {
    private int id;
    private String name;
    private double salary;
    private Department department;

    public Employee(int id, String name, double salary, Department department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public Department getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }   

    public void setSalary(double salary) {
        this.salary = salary;
    }
   
    

    static class Department {
        private int deptId;
        private String deptName;

        public Department(int deptId, String deptName) {
            this.deptId = deptId;
            this.deptName = deptName;
        }

        public int getDeptId() {
            return deptId;
        }

        public void setDeptId(int deptId) {
            this.deptId = deptId;
        }

        public String getDeptName() {
            return deptName;
        }

        public void setDeptName(String deptName) {
            this.deptName = deptName;
        }
    }
}
}