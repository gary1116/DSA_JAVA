import java.util.HashMap;
import java.util.Scanner;
import java.util.stream.IntStream;

public class TwosumTetsing {

    public static int [] twoSumTesting(int arr[],int k){
        int []result= new int[2];
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            int difference=k-arr[i];
            if(map.containsKey(difference)){
                result[0]=difference;
                result[1]=arr[i];
            }else{
                map.put(arr[i],map.getOrDefault(arr[i],0)+1);
            }
        }
        return result;
    }

    public static int [] twoSumIndex(int arr[],int k){
        int []result= new int[2];
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            int difference=k-arr[i];
            if(map.containsKey(difference)){
                result[0]=map.get(difference);
                result[1]=i;
            }else{
                map.put(arr[i],i);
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
        int []result=twoSumTesting(arr,target);
        int [] result2=twoSumIndex(arr,target);
        System.out.println("the numbers are:- ");
        for(int num:result){
            System.out.println(num);
        }
        System.out.println("the index are:- ");
        for(int num:result2){
            System.out.println(num);
        }
    }
}
