public class Main {
    public static void main(String[] args) {
        int a = 10, b = 20;
        int sum = a + b;

        if (sum != 30)
            throw new AssertionError("Test Failed");

        System.out.println("Sum = " + sum);
        System.out.println("Test Passed");
    }
}
