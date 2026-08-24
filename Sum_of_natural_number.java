import java.util.Scanner;

public class Sum_of_natural_number {
    // Sum of natural Number using for loop
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Natural Number : ");
        int num = sc.nextInt();
        int sum = 0 ;
        for (int i = 1 ; i<= num+1; i++){
            sum = sum+i;

        }
        System.out.println("Sum of Natural No :" + sum);
    }
}
