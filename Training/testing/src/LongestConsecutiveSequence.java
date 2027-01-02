import java.util.HashSet;
import java.util.Scanner;
import java.util.stream.IntStream;

public class LongestConsecutiveSequence {

    public static int longestSequenceCheck(int []arr){
        int longest=1;
        HashSet<Integer> set= new HashSet<>();

        for(int i:arr){
            set.add(i);
        }

        for(int num:set){
            if(!set.contains(num-1)){
                int x=num;
                int count=1;
                while(set.contains(x+1)){
                    x=x+1;
                    count=count+1;
                }
            longest=Math.max(longest,count);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("tell me the length of array :-");
        int n =sc.nextInt();



        System.out.println("tell the numbers:- ");
        int [] arr= IntStream.range(0,n).map(i->sc.nextInt()).toArray();

        int result= longestSequenceCheck(arr);
        System.out.println(" teh result is :- "+result);
    }
}
