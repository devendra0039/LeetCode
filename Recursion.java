public class Recursion {
    // Recursive method to calculate the factorial of a number
    public static int factorial(int n) {
        // Base case: factorial of 0 is 1
        if (n == 0) {
            return 1;
        }
        // Recursive case: n! = n * (n-1)!
        else {
            return n * factorial(n - 1);
        }
    }

    public static void main(String[] args) {
        // Example usage
        int result = factorial(5);
        System.out.println("Factorial of 5 is: " + result);
    }
}
