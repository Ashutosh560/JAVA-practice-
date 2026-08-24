import java.sql.SQLOutput;
import java.util.Scanner;

public class Sum_Using_Input {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number : ");
        int a = sc.nextInt();
        System.out.print("Enter Second Number : ");
        int b = sc.nextInt();

        int sum = a +b ;
        System.out.print("Total Sum : " + sum);
    }
}
