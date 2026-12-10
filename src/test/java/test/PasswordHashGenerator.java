
package test;

import java.util.Scanner;
import org.mindrot.jbcrypt.BCrypt;

public class PasswordHashGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter application password: ");
        String password = sc.nextLine();

        String hash = BCrypt.hashpw(
                password, BCrypt.gensalt(12));

        System.out.println("Generated BCrypt hash:");
        System.out.println(hash);

        sc.close();
    }
}
