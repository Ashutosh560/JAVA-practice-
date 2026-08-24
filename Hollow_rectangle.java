import java.util.Scanner;

public class Hollow_rectangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Length :");
        int length = sc.nextInt();
        System.out.print("Enter Breadth : ");
        int breadth = sc.nextInt();
        for(int i = 1; i<=breadth ; i++){
            for (int j = 1 ; j<=length ;j++){
                if (i == 1 || j == length || i== breadth || j ==1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

    }
}
