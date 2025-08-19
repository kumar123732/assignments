import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.Scanner;
public class PositiveorNegative {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter 'a number");
        int num = sc.nextInt();

        if (num >= 0) {
            System.out.println("it is positive num");
        } else {
            System.out.println("it is negative num");
        }
    }
}