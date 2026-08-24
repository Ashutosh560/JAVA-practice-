import java.util.Scanner;

public class Half_pyramid_with_number {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int num2 = 1;
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num2+" " );
                num2 = num2 + 1;

            }
            System.out.println();
        }

    }

}