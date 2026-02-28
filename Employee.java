public class Employee extends Person {
    private String password;
    private String role;
    private double salary;
    private String workSchedule;

    public Employee(String id, String name, String contactInfo, String password, String role, double salary, String workSchedule) {
        super(id , name, contactInfo);
        this.password = password;
        this.role = role;
        this.salary = salary;
        this.workSchedule = workSchedule;
    }

    public Employee(String id, String password, String name, String role){
        super(id, name , "");
        this.password = password;
        this.role = role;
        this.salary = 0.0;
        this.workSchedule = "";
    }

    //Getter and setters(encapsulation)
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public double getSalary() { return salary; }
    public String getWorkSchedule() { return workSchedule; }

    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setWorkSchedule(String workSchedule) { this.workSchedule = workSchedule; }

    @Override
    public String getDetails() {
        return "Employee ID: " + getId() +
                "\nName: " + getName() +
                "\nContact: " + getContactInfo() +
                "\nRole: " + role +
                "\nSalary: RM " + salary +
                "\nSchedule: " + workSchedule;
    }

    @Override
    public String toString() {
        return "ID: " + getId() + ", Name: " + getName() + ", Role: " + role +
                ", Salary: RM " + salary + ", Schedule: " + workSchedule;
    }
}

