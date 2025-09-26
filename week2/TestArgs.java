public class TestArgs {

    public static void main(String[] args) {
        try {
            double num1 = Double.parseDouble(args[0]);
            double num2 = Double.parseDouble(args[1]);
            double result = num1 * num2;
            System.out.println(num1 + " x " + num2 + " = " + result);
        } catch (Exception e) {
            System.out.println("Usage : java TestArgs <number1> <number2>");
        }
    }
}