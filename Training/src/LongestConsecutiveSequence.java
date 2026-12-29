import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class LongestConsecutiveSequence {

    public static int checkLongestConsecutiveSequence(int[] arr){
       if(arr.length==0){
           return 0;
       }
       int count=1;
       int max=1;
       Arrays.sort(arr);

       for(int i=1;i<arr.length;i++){
           if(arr[i]==arr[i-1]){
               continue;
           }

           if(arr[i]-arr[i-1]==1){
               count++;
           }else {
               count=1;
           }
           max=Math.max(max,count);
       }
       return max;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the length of array:-");
        int len=sc.nextInt();
        System.out.println("Enter the value:-");
        int arr[]= IntStream.range(0,len)
                .map(i->sc.nextInt())
                .toArray();
        int result=checkLongestConsecutiveSequence(arr);
        System.out.println("the result is:- "+ result);
    }
}
