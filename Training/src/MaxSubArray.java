import java.util.Arrays;
import java.util.Scanner;

public class MaxSubArray {

    public static int maxSubArray(int[] arr){
        int max=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            int sum=0;
            for (int j=i;j<arr.length;j++){
                sum=arr[j]+sum;
                max=Math.max(sum,max);
            }
        }
        return max;
    }

    public static int kadaneAlgo(int [] arr){
        int sum=arr[0];
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            sum=Math.max(arr[i],sum+arr[i]);
            max=Math.max(sum,max);
        }
        return max;
    }

    public static int[] checkArray(int [] arr){
        int max=arr[0];
        int sum=arr[0];

        int tempStart=0;
        int start=0;
        int end=0;

        for(int i=1;i<arr.length;i++){
            if(arr[i]>arr[i]+sum){
                sum=arr[i];
                tempStart=i;
            }else{
                sum=sum+arr[i];
            }
            if(sum>max){
                max=sum;
                start=tempStart;
                end=i;
            }
        }
        return Arrays.copyOfRange(arr,start,end+1);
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
        int result=maxSubArray(arr);
        System.out.println("the maximum val from a sub array is :-"+result);
        int result2=kadaneAlgo(arr);
        System.out.println("the maximum val from a sub array is :-"+result2);

        int [] subArray=checkArray(arr);
        for(int val:subArray){
            System.out.println(val);
        }
    }
}
