import java.util.Scanner;

public class opposite_Half_pyramid {
    public  static void main (String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number : ");
            int num1 = sc.nextInt();

            for (int i = num1; i>= num1; i--){
                for (int j = 1; j<=i ; j++){
                    System.out.print("*");
                }
                System.out.println();
            }


    }

}
