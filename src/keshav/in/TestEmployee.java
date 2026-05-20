package keshav.in;

public class TestEmployee {
    public static void main(String[] args) {
        Employee emp =new Employee("keshav",20,25000,"goswami");
        System.out.println(emp.getEmployeeDetails());
        emp.setName("kailash");
        System.out.println(emp.getEmployeeDetails());

    }
}
