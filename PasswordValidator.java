import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isValid = false;

        while (!isValid) {
            System.out.print("Enter the password: ");
            String pw = sc.nextLine();
            boolean uppercase = false;
            boolean digit = false;
            for (int i = 0; i < pw.length(); i++) {
                char ch = pw.charAt(i);

                if (Character.isUpperCase(ch)) {
                    uppercase = true;
                }

                if (Character.isDigit(ch)) {
                    digit = true;
                }
            }
            if (pw.length() < 8) {
                System.out.println("Password must be at least 8 characters long");
            }
            else if (!uppercase) {
                System.out.println("There is no uppercase letter");
            }
            else if (!digit) {
                System.out.println("There is no digit");
            }
            else {
                System.out.println("Valid password!");
                isValid = true;
            }
    
        }
        sc.close();
    }
}