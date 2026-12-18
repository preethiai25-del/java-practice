class MethodOverloading {
    static void add(int a, int b)
    {
        System.out.println("Sum:"+(a+b));
    }
    static void add (int d, float e)
    {
        System.out.println("Sum : "+(d+e));
    }
    public static void main(String[] args) {
        add(5,5);
        add(5,5.5);
    }
}