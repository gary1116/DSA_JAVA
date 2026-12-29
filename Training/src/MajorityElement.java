import java.util.HashMap;
import java.util.Scanner;
import java.util.stream.IntStream;

public class MajorityElement {

    public static int majorityCheck(int []arr){
        int n =arr.length;
        int half=n/2;

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for (int i=0;i<arr.length;i++){
            if(map.get(arr[i])>half){
                return arr[i];
            }
        }
        return -1;
    }
    
    public static int majorityElement(int []arr){
        int candidate=0;
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(candidate==0){
                candidate=arr[i];
            }

            if(arr[i]==candidate){
                count++;
            }else{
                count--;
            }

        }
        return candidate;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the length of array:-");
        int len=sc.nextInt();
        System.out.println("Enter the value:-");
        int arr[]= IntStream.range(0,len)
                .map(i->sc.nextInt())
                .toArray();
        int result=majorityElement(arr);
        System.out.println("the result is:- "+result);

    }
}
