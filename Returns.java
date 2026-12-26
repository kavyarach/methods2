public class returns
{
    public static int calculateDistance(int speed, int time)
    {
        int distance = speed * time;
        return distance;
    }

    public static double calculateFinalPrice(double price, double discount)
    {
        double final_price = price - (price * discount / 100);
        return final_price;
    }

    public static int calculateRent(int rentPerDay, int numberOfDays)
    {
        int total_rent = rentPerDay * numberOfDays;
        return total_rent;
    }

    public static double calculateFuelCost(double fuelPrice, double litres)
    {
        double total_fuel = fuelPrice * litres;
        return total_fuel;
    }

    public static int calculateWorkingHours(int days, int hoursPerDay)
    {
        int totalWorkingHours = days * hoursPerDay;
        return totalWorkingHours;
    }

    public static int calculateInternetBill(int monthlyCharge, int extraUsageCharge)
    {
        int total_internetBill = monthlyCharge + extraUsageCharge;
        return total_internetBill;
    }

    public static int calculatePrintingCost(int costPerPage, int numberOfPages)
    {
        int total_printing_cost = costPerPage * numberOfPages;
        return total_printing_cost;
    }

    public static double calculateTriangleArea(double base, double height)
    {
        double triangle_area = (base * height) / 2;
        return triangle_area;
    }

    public static int calculateSquarePerimeter(int side)
    {
        int square_perimeter = 4 * side;
        return square_perimeter;
    }

    public static int convertToMinutes(int hours)
    {
        int minutes = hours * 60;
        return minutes;
    }

    public static void main(String[] args)
    {
        System.out.println("The total distance: " + calculateDistance(150, 2));
        System.out.println("Final price: " + calculateFinalPrice(1000, 10));
        System.out.println("Total rent: " + calculateRent(300, 9));
        System.out.println("Total fuel: " + calculateFuelCost(80, 5));
        System.out.println("Total working hours: " + calculateWorkingHours(30, 8));
        System.out.println("Total internet bill: " + calculateInternetBill(2000, 200));
        System.out.println("Total printing cost: " + calculatePrintingCost(2, 30));
        System.out.println("Area of triangle: " + calculateTriangleArea(5, 4));
        System.out.println("Perimeter of square: " + calculateSquarePerimeter(3));
        System.out.println("Hours in minutes: " + convertToMinutes(6));
    }
}