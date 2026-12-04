import java.util.Arrays;
import java.util.Scanner;

public class RemoveDuplicate {
    public static int onlydistint(int[]arr){
        return Math.toIntExact(Arrays.stream(arr).distinct().count());
    }

    public static int[] onlydistinctValues(int [] arr){
        return Arrays.stream(arr).distinct().toArray();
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

       int count=onlydistint(arr);
        int [] distinct=onlydistinctValues(arr);

        System.out.println("The count of distinct values is :-"+count);
        for(int val:distinct){
            System.out.println(val);
        }
    }
}
