class Methods{
    static void add()
    {
        int a = 10;
        int b = 20; 
        System.out.println("Sum:"+(a+b));
    }
    static void add(int a, int b)
    {
        System.out.println("Sum :"+(a+b));
    }
    static int add()
    {
        int a = 10, b = 20;
        return a+b;
    }
    static int add(int a , int b)
    {
        return a+b;
    }
    public static void main(String[] args) {
        System.out.println(add(a: 10,b:20));

    }
}