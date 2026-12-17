import java.util.Scanner;

public class AotD6{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a password: ");
        String password = scanner.nextLine();

        while(password.length() < 8){
            System.out.print("Must be at least 8 characters. Enter a password: ");
            password = scanner.nextLine();
        }

        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (c >= 'a' && c <= 'z') {
                hasLower = true;
            } else if (c >= 'A' && c <= 'Z') {
                hasUpper = true;
            } else if (c >= '0' && c <= '9') {
                hasDigit = true;
            } else {
                hasSpecial = true;
            }
        }

        System.out.println("Has lowercase: " + hasLower);
        System.out.println("Has uppercase: " + hasUpper);
        System.out.println("Has digit: " + hasDigit);
        System.out.println("Has special character: " + hasSpecial);
        System.out.println("Password is valid: "
                + (hasLower && hasUpper && hasDigit && hasSpecial));

        scanner.close();
    }
}
