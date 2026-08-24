import java.util.Scanner;

public class Leap_Year {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Year :");
        int year = sc.nextInt();
        if (year % 4 == 0 && year % 100 == 0 ){
            System.out.println("This is Leap Year ");
        }
        else{
            System.out.println("This is not Leap Year");
        }

    }
}
