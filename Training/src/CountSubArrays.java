import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class CountSubArrays {

    public static int countSubArrayValue(int [] arr,int target){
        int count=0;
        for(int i=0;i<arr.length;i++){
        int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
            if(sum==target){
                count++;
                }
            }

        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the length of array:-");
        int len=sc.nextInt();
        System.out.println("Enter the value:-");
        int arr[]= IntStream.range(0,len)
                .map(i->sc.nextInt())
                .toArray();
        System.out.println("Enter the target value the sub arrays should match:-");
        int target=sc.nextInt();
        int result=countSubArrayValue(arr,target);
        System.out.println("the result is:- "+ result);
    }

}



