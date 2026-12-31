import java.util.HashMap;
import java.util.Scanner;
import java.util.stream.IntStream;

public class TwoSum {

    public static int[] twoSum(int [] arr, int k){
        int [] result=new int[2];
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int diff = k-arr[i];

            if(map.containsKey(diff)){
                result[0]=i;
                result[1]=map.get(diff);
                return result;
            }else{
                map.put(arr[i],i);
            }
        }
        return result;

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("tell me the length of array :-");
        int n =sc.nextInt();



        System.out.println("tell the numbers:- ");
        int [] arr= IntStream.range(0,n).map(i->sc.nextInt()).toArray();

        System.out.println("tell teh targetr: -");
        int k=sc.nextInt();
        int [] result= twoSum(arr,k);

       for(int v:result){
           System.out.println(v);
       }
    }
}
