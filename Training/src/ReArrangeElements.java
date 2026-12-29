import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ReArrangeElements {

    public static int [] reArrangeIt(int [] arr){

        int [] result= new int[arr.length];
       int positive=0;
       int negative=1;

       for(int i=0;i<arr.length;i++){
           if(arr[i]>0){
               result[positive]=arr[i];
               positive=positive+2;
           } else if (arr[i]<0) {
               result[negative]=arr[i];
               negative=negative+2;
           }
       }
       return result;

    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the length of array:-");
        int len=sc.nextInt();
        System.out.println("Enter the value:-");
        int arr[]= IntStream.range(0,len)
                .map(i->sc.nextInt())
                .toArray();
        int []result=reArrangeIt(arr);
        System.out.println("the result is:- "+ Arrays.toString(result));
    }
}
