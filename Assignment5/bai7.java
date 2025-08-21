
package Assignment5;
import java.util.*;

public class bai7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int secret = rand.nextInt(100) + 1;
        int guess;

        do {
            System.out.print("Nhap so du đoan (1-100): ");
            guess = sc.nextInt();

            if (guess > secret) {
                System.out.println("So ban nhap lon hon!");
            } else if (guess < secret) {
                System.out.println("So ban nhap nho hon!");
            }
        } while (guess != secret);

        System.out.println("Chuc mung ban da nhap dung: " + secret);
    }
}

