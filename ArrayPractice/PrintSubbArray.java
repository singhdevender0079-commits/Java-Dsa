package ArrayPractice;
public class PrintSubbArray {
    public static void subbArray(int arr[]) {
      int max=Integer.MIN_VALUE;
      
        for(int i=0; i<arr.length; i++){
               int sum=0;
              
            int start=i;
            for(int j=i+1;j<arr.length;j++){
                int end=j;
                    for(int k=start;k<end; k++){
                System.out.print(arr[k]);
                sum+=arr[k];
            }


            System.out.println("");
            }
        System.out.println(" ");
          System.out.println("sum ="+ sum);
                if(max<sum){
    max=sum;
}
        }

  System.out.println("max ="+max);
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        subbArray(arr);
    }
}
