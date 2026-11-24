import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.IntStream;

public class TwoSum {

    public static int[] practice2Sum(int []arr, int target){
        int [] result=new int[2];

        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int complement=target-arr[i];
                if(map.containsKey(complement)){
                    result[0]=map.get(complement);
                    result[1]=i;
                }else{
                    map.put(arr[i],i);
                }
        }
        return result;

    }

    public static int[] twoSum(int []arr, int target){
        int[] result= new int[2];
        for(int i=0;i<arr.length;i++){

            for(int j=i;j<arr.length-1;j++){
                if(arr[j]+arr[j+1]==target){
                    result[0]=arr[j];
                    result[1]=arr[j+1];
                }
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
        System.out.println("Enter the target value:-");
        int target=sc.nextInt();
//        int[] result=practice2Sum(arr,target);
        int []result=twoSum(arr,target);
        System.out.println("the numbers are:- ");
        for(int num:result){
            System.out.println(num);
        }
    }
}
