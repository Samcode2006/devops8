public class Main {
    public static void main(String[] args) {
        int a = 50, b = 50;
        int sum = a + b;

        if (sum != 100)
            throw new AssertionError("Test Failed");

        System.out.println("Sum = " + sum);
        System.out.println("Test Passed");
    }
}
