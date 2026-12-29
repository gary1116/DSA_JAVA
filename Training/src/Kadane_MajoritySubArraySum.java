import java.util.Scanner;
import java.util.stream.IntStream;

public class Kadane_MajoritySubArraySum {

    public static int kadaneCheck(int [] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(sum<0){
                sum=0;
            }
                sum=sum+arr[i];

        }
        return sum;
    }

    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of array:- ");
        int length=sc.nextInt();

        System.out.println("enter the numbers:- ");
        int []arr= IntStream.range(0,length)
                .map(i->sc.nextInt())
                .toArray();
        int result= kadaneCheck(arr);

        System.out.println("The maximum sub array sum is :-"+ result);


    }
}
