public class Test
{
    public static String staticM()
    {
        return "Static method here";
    }

    public String nonstaticM()
    {
        return "Non-static method here";
    }

    static
    {
        System.out.println(staticM());

        // Direct calling is not allowed:
        // System.out.println(nonstaticM());

        Test t = new Test();
        System.out.println(t.nonstaticM());
    }

    public static void main(String[] args)
    {
    }
}