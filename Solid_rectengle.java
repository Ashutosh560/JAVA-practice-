import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class Solid_rectengle {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Length of Rectngle : ");
        int length = sc.nextInt();
        System.out.print("Enter Breadth of Rectngle : ");
        int breadth = sc.nextInt();
        for (int i = 1;i<=breadth ;i++){
            for (int j = 1; j<=length ; j++){
                System.out.print("*  " );
            }
            System.out.println();
        }
    }
}
