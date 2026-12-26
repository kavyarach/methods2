public class Product
{
    public static String displayProduct()
    {
        String product_name = "Table";
        double price = 550;

        return product_name + "\n" + price;
    }

    {
        System.out.println("Product Details:");
        System.out.println(displayProduct());
    }

    public static void main(String[] args)
    {
        Product p = new Product();
    }
}