import java.util.Scanner;

public class Electricity_Bill {
    public static void main(String[] args){
        // find the electricity of your house having 100 unit in a month with 8 Rs per unit [penalty 100 Rs ]
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Electricity Bill : ");
        float unit = sc.nextFloat();
        System.out.print("Enter month  : ");
        int month = sc.nextInt();

        float Electricity_Bill = unit * 8;
        float penalty = Electricity_Bill + (100* month) ;

        if (unit <= 100){
            System.out.println("Electricity Bill :" + Electricity_Bill);
        }
        else{
            System.out.println("Electricity Bill With penalty" + penalty);
        }

    }
}
