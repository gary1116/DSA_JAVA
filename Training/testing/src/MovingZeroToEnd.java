import java.util.Scanner;
import java.util.stream.IntStream;

public class MovingZeroToEnd {

    public static int [] zeroToEnd(int []arr){
        int i =0;
        for(int j =0;j<arr.length;j++){
            if(arr[j]!=0){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            }
        }


        return arr;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("tell me the length of array :-");
        int n =sc.nextInt();



        System.out.println("tell the numbers:- ");
        int [] arr= IntStream.range(0,n).map(i->sc.nextInt()).toArray();

        int []result= zeroToEnd(arr);

        for(int val:result){
            System.out.println(val);
        }
    }
}
