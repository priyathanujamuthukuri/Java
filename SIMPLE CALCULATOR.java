class Calculator
{
    static void addition(int a, int b)
    {
        int result = a + b;
        System.out.println("Result of " + a + " + " + b + " is : " + result);
    }
    static void subraction(int a, int b)
    {
        int result = a - b;
        System.out.println("Result of " + a + " - " + b + " is : " + result);
    }
    static void multiply(int a, int b)
    {
        int result = a * b;
        System.out.println("Result of " + a + " * " + b + " is : " + result);
    }
    static void division(int a, int b)
    {
        if(b != 0)
        {
            int result = a / b;
            System.out.println("Result of " + a + " / " + b + " is : " + result);
        }
        else
        {
            System.out.println("Result of " + a + " / " + b + " is : cannot divide wth 0");
        }
    }
    public static void main(String[] args)
    {
        addition(10,17);
        subraction(10,17);
        multiply(10,17);
        division(10,0);
    }
}