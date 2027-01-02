import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

public class LeadersInAnArray {

    public static int  [] checkLeaders(int [] arr){
        List<Integer> list= new ArrayList<>();


        for(int i=0;i<arr.length;i++){
                boolean leader=true;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>arr[i]){
                    leader=false;
                    break;
                }
            }
            if(leader==true){
                list.add(arr[i]);
            }
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    public static int [] checkLeadersOptimal(int [] arr){
        List<Integer> list= new ArrayList<>();
        int max=Integer.MIN_VALUE;
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]>max){
                list.add(arr[i]);
            }
            max=Math.max(arr[i],max);
        }

        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);

            System.out.println("tell me the length of array :-");
            int n =sc.nextInt();



            System.out.println("tell the numbers:- ");
            int [] arr= IntStream.range(0,n).map(i->sc.nextInt()).toArray();

            int [] result= checkLeadersOptimal(arr);
            for(int num:result){
                System.out.println(num);
            }
    }
}
