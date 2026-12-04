import java.util.Scanner;

public class MaximumAverageSubArray {

    public static double maxAvgSum(int []arr,int k){
        double result= Double.NEGATIVE_INFINITY;
        for(int i=0;i<=arr.length-k;i++){
            int count=0;
            double avg=0.0;

            for(int j=i;j<arr.length;j++){
                if(count<k){
                    avg=avg+arr[j];
                    count++;
                }else{
                    break;
                }
            }
            avg=avg/k;
            result=Math.max(result,avg);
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

        double result= maxAvgSum(arr,k);
        System.out.println("the max product from sub array from given array is :- "+result);
    }
}
