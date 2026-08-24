import java.util.Scanner;

public class Inverted_rotated_half_pyramid {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int lauda = sc.nextInt();
        for (int i =1 ;i<= lauda ; i++){
            for (int j= 1 ; j<= lauda -i +1 ;j++){
                System.out.print(" ");

            }
            for (int k = 1 ;k<= i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
