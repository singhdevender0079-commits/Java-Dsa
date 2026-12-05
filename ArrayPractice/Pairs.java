package ArrayPractice;

public class Pairs {
    public static void pair(int arr[] ) {
        for(int i=1; i<arr.length-1; i++){
int  start=i;
for(int j=i+1;j<arr.length; j++){
    System.out.print("("+start+","+j+")");
}
System.out.println(" ");
        }
        
    }
        public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        pair(arr);
    }
}
