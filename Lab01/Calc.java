public class Calc {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Error: Please provide exactly two integers.");
            System.out.println("Usage: java Calc <num1> <num2>");
            return;
        }

        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);

        System.out.println("Sum:            " + (a + b));
        System.out.println("Subtraction:    " + (a - b));
        System.out.println("Multiplication: " + (a * b));

        if (b != 0) {
            System.out.println("Division:       " + (a / b));
            System.out.println("Remainder:      " + (a % b));
        } else {
            System.out.println("Division:       Cannot divide by zero");
            System.out.println("Remainder:      Cannot divide by zero");
        }
    }
}
