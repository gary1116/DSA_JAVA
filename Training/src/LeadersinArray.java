import java.util.*;
import java.util.stream.IntStream;

public class LeadersinArray {

    public static int []checkingLeaders(int [] arr){
        List<Integer> list=new ArrayList<>();

        if(arr.length==1){
            return arr;
        }

        int max=arr[arr.length-1];
        list.add(max);
        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]>max){
                list.add(arr[i]);
                max=arr[i];
            }
        }
        Collections.reverse(list);
        return list.stream().mapToInt(Integer::intValue).toArray();

    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the length of array:-");
        int len=sc.nextInt();
        System.out.println("Enter the value:-");
        int arr[]= IntStream.range(0,len)
                .map(i->sc.nextInt())
                .toArray();
        int []result=checkingLeaders(arr);
        System.out.println("the result is:- "+ Arrays.toString(result));
    }
}
