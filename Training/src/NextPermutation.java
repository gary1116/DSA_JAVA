import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class NextPermutation {

    public static int[] nextPermutation(int []arr){
        int breakpoint=-1;

        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                breakpoint=i;
                break;
            }
        }

        if(breakpoint!=-1){
            for(int i=arr.length-1;i>breakpoint;i--){
                if(arr[i]>arr[breakpoint]){
                    int temp=arr[breakpoint];
                    arr[breakpoint]=arr[i];
                    arr[i]=temp;

                    break;
                }
            }
        }
        int left=breakpoint+1;
        int right=arr.length-1;
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the length of array:-");
        int len=sc.nextInt();
        System.out.println("Enter the value:-");
        int arr[]= IntStream.range(0,len)
                .map(i->sc.nextInt())
                .toArray();
        int []result=nextPermutation(arr);
        System.out.println("the result is:- "+ Arrays.toString(result));
    }
}
