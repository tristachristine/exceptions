// Created by trista.yaskus@malad.us
// Created for Software and Programming Dev 1

public class Array {
    public static void main(String[] args) {
        // Creates an array
        String[] arr = new String[10];
        // Catches the exception when code is running
        try {
            System.out.println(arr[12]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception Caught: ArrayIndexOutOfBoundsException, Cause: " + e.getMessage());
        }
    }
}
