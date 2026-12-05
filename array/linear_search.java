package array5;
import java.util.*;
public class linear_search {
    public static int linearSearch(int arr[],int key){
for(int i=0; i<arr.length;  i++){
if (arr[i]==key) {
return i;
}
}
return  -1;
    }
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the size of array");
    int a=sc.nextInt();
    System.out.println("Enter the elements of array");
        int arr[] =new int[a];
    for(int i=0; i<a; i++){
        int b=sc.nextInt();
arr[i]=b;
    }
System.out.println("enter key to find index");
int key=sc.nextInt();
  System.out.println(  linearSearch(arr,key));
}
     
}