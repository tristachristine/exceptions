// Created by trista.yaskus@malad.us
// Created for Software and Programming Dev 1

public class Division {
    public static void main(String[] args) {
        try {
            // Attempts to divide 16 by 0
            System.out.println(16 / 0);

        } catch (ArithmeticException e) {
            System.out.println("Exception Caught: ArithmeticException, Cause: " + e.getMessage());
        }
    }
}
