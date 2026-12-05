package ArrayPractice;

public class LargectInArray {
    public static int largestElement(int arr[],int i) {
        if(i==arr.length-1){
            return arr[i];
        }
int max=largestElement(arr, i+1);

return Math.max(max, arr[i]);
    }
    public static void main(String[] args) {
        int arr[]={1,2,5,8,9,6};
       System.out.println( largestElement(arr,0));
    }
}
