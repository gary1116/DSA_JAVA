import java.util.Scanner;
import java.util.stream.IntStream;

public class BuyAndSell {

    public static int checkProfit(int [] arr){
    int profit=0;
    for(int i=0;i<arr.length;i++){

        for(int j=i+1;j<arr.length;j++){
        profit=Math.max(arr[j]-arr[i],profit);
        }
    }
    return profit;
    }

    public static int priceCheck(int []arr){
        int minPrice=arr[0];
        int profit=0;
        for(int i=0;i< arr.length;i++){
            minPrice=Math.min(minPrice,arr[i]);
            profit=Math.max(profit,arr[i]-minPrice);
        }
        return profit;
    }

    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of array:- ");
        int length=sc.nextInt();

        System.out.println("enter the numbers:- ");
        int [] arr= IntStream.range(0,length)
                        .map(i->sc.nextInt())
                        .toArray();

        int result=priceCheck(arr);
        System.out.println("The maximum profit is :-"+ result);


    }
}
