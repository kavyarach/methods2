public class Employee
{
    public String displayEmployee()
    {
        String employee_name = "Kavya";
        int employee_id = 101;
        String employee_department = "IT";

        return employee_name + "\n" + employee_id + "\n" + employee_department;
    }

    {
        System.out.println("Employee Details:");
        System.out.println(displayEmployee());
    }

    public static void main(String[] args)
    {
        Employee e = new Employee();
    }
}