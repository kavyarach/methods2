public class Demo
{
    public static String staticMethod()
    {
        String x = "This is a static method";
        return x;
    }

    public String nonStaticMethod()
    {
        String y = "This is a non-static method";
        return y;
    }

    static
    {
        System.out.println("Static Block:");
        System.out.println(staticMethod());
    }

    {
        System.out.println("Non-Static Block:");
        System.out.println(staticMethod());
        System.out.println(nonStaticMethod());
    }

    public static void main(String[] args)
    {
        Demo d = new Demo();
    }
}