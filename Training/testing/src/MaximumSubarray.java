import java.util.Scanner;
import java.util.stream.IntStream;

public class MaximumSubarray {

    public static int maximumValue(int [] arr){
        int max=Integer.MIN_VALUE;
        int sum=0;

        for(int i=0;i<arr.length;i++){
            if(sum<0){
                sum=0;
            }
            sum=sum+arr[i];
            max=Math.max(sum,max);
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("tell me the length of array :-");
        int n =sc.nextInt();



        System.out.println("tell the numbers:- ");
        int [] arr= IntStream.range(0,n).map(i->sc.nextInt()).toArray();

        int result= maximumValue(arr);
        System.out.println(" teh result is :- "+result);
    }
}
