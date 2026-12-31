import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.IntStream;

public class MajorityElem {

    public static int majorityElementCheck(int [] arr){
        int half= arr.length/2;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            if(entry.getValue()>half){
                return entry.getKey();
            }
        }

        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])>half){
                return arr[i];
            }
        }
        return -1;
    }


    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("tell me the length of array :-");
        int n =sc.nextInt();



        System.out.println("tell the numbers:- ");
        int [] arr= IntStream.range(0,n).map(i->sc.nextInt()).toArray();

        int result= majorityElementCheck(arr);
        System.out.println(" teh result is :- "+result);
    }
}
