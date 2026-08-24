import java.util.Scanner;

public class Table_by_user {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number for table : " );
        int num = sc.nextInt();
        for (int i = 1;i<10+1 ; i++){
            System.out.println(num + "X" + i + "=" +num*i);
        }
    }
}
