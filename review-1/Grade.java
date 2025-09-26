public class Grade {
    public static void main(String[] args) {
        try {
            if (args.length != 1) {
                System.out.println("Please enter your score");
                System.exit(1);
            }
            int score = Integer.parseInt(args[0]);
            String grade = "";
            if (score > 100 || score < 0) {
                System.out.println("Please enter number 0 - 100");
            } else {
                if (score >= 80) {
                    grade = "A";
                } else if (score >= 70) {
                    grade = "B";
                } else if (score >= 60) {
                    grade = "C";
                } else if (score >= 50) {
                    grade = "D";
                } else {
                    grade = "F";
                }
                System.out.println("Grade " + grade);
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter integer number");
        }
    }
}
