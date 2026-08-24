public class Swapping {
    public static void main (String[] args){
        int a = 14;
        int b = 32;

        int temp = a ;
        // temp is a temperory value of a
         a = b ;
         // change the value of a from b
         b = temp ;
         // now b copy veriable from temp which is copy from a
        System.out.println(a);
        System.out.println(b);
    }
}
