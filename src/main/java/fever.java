import java.util.Scanner;
public class fever {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int num=sc.nextInt();
        if (num>100){
            System.out.println("u have fever");
        }else {
            System.out.println("u dont have fever");
        }
    }
}
