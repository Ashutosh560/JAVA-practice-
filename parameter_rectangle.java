import java.util.Scanner;

public class parameter_rectangle {
    public  static void main (String[] args){
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter a length : ");
        float len = sc.nextFloat();
        System.out.print("Enter a Breadth : ");

        float breadth = sc.nextFloat();
        float parameter = 2 *(len + breadth);

        System.out.print("Parameter : " +parameter);


    }
}
