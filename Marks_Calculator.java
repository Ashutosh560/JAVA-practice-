import java.util.Scanner;

public class Marks_Calculator {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Physics Marks : ");
        double Physics = sc.nextDouble();
        System.out.print("Enter Your OOps Marks : ");
        double OOps = sc.nextDouble();
        System.out.print("Enter Your Math Marks : ");
        double Math = sc.nextDouble();
        System.out.print("Enter Your English Marks : ");
        double English = sc.nextDouble();
        System.out.print("Enter Your Java Marks : ");
        double java = sc.nextDouble();

        double Total = Physics + OOps +Math +English+java;
        System.out.println("Total Marks : " +Total);

        double Average = Total/5;
        System.out.println("Percentage :" +Average);
    }
}
