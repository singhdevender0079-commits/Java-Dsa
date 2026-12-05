package ArrayPractice;

public class MinInArray {
    public static int minElement(int arr[] ,int i) {
        if (i==arr.length-1) {
            return arr[i];
        }
        int min=minElement(arr, i+1);
        return  Math.min(arr[i], min);
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
System.out.println(minElement(arr, 0));
    }
}
