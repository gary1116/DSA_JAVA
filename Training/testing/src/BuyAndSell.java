import java.util.Scanner;
import java.util.stream.IntStream;

public class BuyAndSell {

    public static int checkBuyAndSell(int [] arr){
        int profit=0;
        int minPrice=arr[0];
        for(int i =0;i<arr.length;i++){
            minPrice=Math.min(arr[i],minPrice);
            profit=Math.max(arr[i]-minPrice,profit);
        }
        return profit;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("tell me the length of array :-");
        int n =sc.nextInt();



        System.out.println("tell the numbers:- ");
        int [] arr= IntStream.range(0,n).map(i->sc.nextInt()).toArray();

        int result= checkBuyAndSell(arr);
        System.out.println(" teh result is :- "+result);
    }
}
