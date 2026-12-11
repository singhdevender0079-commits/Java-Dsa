package SortingPractice;

public class BubbleSort {
    public static void Sort(int arr[]) {
        for(int i=0; i<arr.length; i++){
            for(int j=i; j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }

    }
    public static void main(String[] args) {
        int arr[]={5,3,2,1,6,9};
        Sort(arr);
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }    
}
