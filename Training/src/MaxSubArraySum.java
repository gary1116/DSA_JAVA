import java.util.Scanner;

public class MaxSubArraySum {

        public static int maxSum(int [] arr,int k){
           int result=Integer.MIN_VALUE;
           for(int i=0;i<arr.length-k;i++){
               int count=0;
               int sum=0;
               for(int j=i;j<arr.length;j++){
                   if(count<k){
                       sum=sum+arr[j];
                       count++;
                   }else{
                       break;
                   }
               }
               result=Math.max(sum,result);
           }
            return result;
        }

    public static void main(String[] args) {


        Scanner sc= new Scanner(System.in);
        System.out.println("enter the length of array:-");
        int len= sc.nextInt();
        System.out.println("enter the values of array:-");
        int [] arr=new int[len];
        for(int i=0;i<len;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("How many elements exactly it should have?");
        int k =sc.nextInt();

        int result= maxSum(arr,k);
        System.out.println("the max product from sub array from given array is :- "+result);
    }
}
