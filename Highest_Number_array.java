public class Highest_Number_array {
    public void main(String[] args){
        int[] arr = {10, 25, 7, 42, 18};

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max= arr[i];   // assignment operator
            }
        }

        System.out.println("Highest number: " + max);



    }
}
