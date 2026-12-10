package ArrayPractice;
class PrefixSum{
    public static void subbArraySum(int arr[]) {
        int prefix[]=new int[arr.length];
        int Max=Integer.MIN_VALUE;
prefix[0]=arr[0];
for(int i=1; i<arr.length;i++){
    prefix[i]=prefix[i-1]+arr[i];
}
for(int i=0; i<arr.length; i++){
    int start=i;
    for(int j=start; j<arr.length;j++){
int end=j;
int sum;
if(start == 0){
    sum = prefix[end];
} else {
    sum = prefix[end] - prefix[start-1];
}

if (Max<sum) {
    Max=sum;
}
    }

}
System.out.println(Max);
    }
    public static void main(String arg[]){
int arr[]={1,-2,6,-1,3};
subbArraySum(arr);
    }
}