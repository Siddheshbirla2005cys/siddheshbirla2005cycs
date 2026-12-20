interface Calculator
{
    void addition();
    void subtraction();
    void multiplication();
    void division();
}

class Calculation implements Calculator
{
    int a = 20, b = 10;

    public void addition()
    {
        System.out.println("Addition: " + (a + b));
    }

    public void subtraction()
    {
        System.out.println("Subtraction: " + (a - b));
    }

    public void multiplication()
    {
        System.out.println("Multiplication: " + (a * b));
    }

    public void division()
    {
        System.out.println("Division: " + (a / b));
    }
}

class Main
{
    public static void main(String args[])
    {
        Calculation c = new Calculation();

        c.addition();
        c.subtraction();
        c.multiplication();
        c.division();
    }
}
