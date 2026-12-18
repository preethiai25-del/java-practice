class Billing {
    static void generateBill(double price, int quantity)
    {
        System.out.println("Subtotal : "+(price*quantity));
    }
    static double generateBill(int quantity, double price)
    {
        return quantity*price;
    }
    static double generateBill(int price)
    {
        return price/100*12;
    }
    public static void main(string args[])
    {
        generateBill(price:35.5, quantity:5);
        System.out.println("Subtotal : "+generateBill(quantity:5,price:35.5));
        System.out.println("Tax amount : "+generateBill(price:35.5));
    }
}