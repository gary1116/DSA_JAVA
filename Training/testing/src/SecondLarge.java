import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.IntStream;

public class SecondLarge {

    public static int checkSecondLargest(int []arr){
        int largest= Integer.MIN_VALUE;
        int secondLargest= Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                secondLargest=largest;
                largest=arr[i];

            } else if (arr[i]>secondLargest && arr[i]<largest) {
                secondLargest=arr[i];
            }
        }
    return secondLargest;
    }

    public static int secondLargestStreams (int []arr){
        return Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(-1);
    }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("tell me the length of array :-");
        int n =sc.nextInt();



        System.out.println("tell the numbers:- ");
        int [] arr= IntStream.range(0,n).map(i->sc.nextInt()).toArray();

        int result= checkSecondLargest(arr);

        System.out.println("teh value is :- "+result);
    }
}
