
//Linear Search Code
public class linearSearch {
    public static void main(String[] args) {
        int[] arr = {2,3,5,6,7,8,9};
        int ans = linearSearchArray(arr,6);
        System.out.println(ans);
    }
    static int linearSearchArray(int[] arr,int target){
        if(arr[target] == 0){
            return -1;
        }
        for(int i=0;i<arr.length;i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return 0;
    }
}
