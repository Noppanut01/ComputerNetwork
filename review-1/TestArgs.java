public class TestArgs {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Usage: java TestArgs <number1><number2>");
            } else {
                Double num1 = Double.parseDouble(args[0]);
                Double num2 = Double.parseDouble(args[1]);
                Double result = num1 * num2;
                System.out.println(num1 + " x " + num2 + " = " + result);
            }
        } catch (NumberFormatException e) {
            // e.printStackTrace();
            System.out.println("Please enter number");
        }
    }
}
