import java.sql.SQLOutput;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first Number : ");
        float num1= sc.nextFloat();
        System.out.print("Enter Second Number : ");
        float num2 = sc.nextFloat();
        float Add  = num1+num2 ;
        float Sub = num1-num2 ;
        float Mul = num1*num2 ;
        float Div = num1/num2 ;
        System.out.print("Chhose Num 1 = Addition \n2 = Substraction\n3 = multiply\n4 = Division");
        int choose = sc.nextInt();

        switch (choose){
            case  1 :
                System.out.println("Addition");
                System.out.println("Addition : "+ Add);
                break;
            case  2:
                System.out.println("Substraction");
                System.out.println("Substraction : "+Sub);

                break;
            case  3 :
                System.out.println("Multiply");
                System.out.println("Multiply : "+ Mul);

                break;
            case  4 :
                System.out.println("Division");
                System.out.println("Division : "+ Div);

                break;
            default:
                System.out.println("Choose till 4  ");
        }

    }
}
