import java.util.Arrays;
import java.util.Scanner;

public class MultiDimensionalArray {

    public static void main(String[] args) {
        int[][] arr= new int[3][3];
        Scanner sc = new Scanner(System.in);
        System.out.println(arr.length);

        //input
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++) {
                arr[row][col] = sc.nextInt();
            }
        }

        //Output
//        for(int row=0;row<arr.length;row++){
//            for(int col=0;col<arr[row].length;col++){
//                System.out.print(arr[row][col] + " ");
//            }
//            System.out.println();
//        }

        //output
        for(int[] a:arr){
            System.out.println(Arrays.toString(a));
        }
    }
}
