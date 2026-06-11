//Max From an array
public class Q2 {
    public static void main(String[] args) {
        int[] arr={21,33,45,22,88};
        System.out.println(maxNumber(arr));
    }

    public static int maxNumber(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
