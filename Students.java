public class Student
{
    public static String displayCollege()
    {
        String college_name = "MRCET";
        return college_name;
    }

    static
    {
        System.out.println("College Name: " + displayCollege());
    }

    public static void main(String[] args)
    {
    }
}