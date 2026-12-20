class Main
{
    public static void main(String[] args)
    {
        Runnable r = () ->
        {
            System.out.println("Hello Students!");
            System.out.println("Welcome to Java Lambda Expressions");
        };

        r.run();
    }
}