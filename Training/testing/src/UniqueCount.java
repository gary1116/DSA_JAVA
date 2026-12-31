import java.util.Scanner;
import java.util.stream.IntStream;

public class UniqueCount {

    public static int uniqueCheck(int []arr){
        int i=0;
        if(arr.length==0){
            return 0;
        }
        for(int j=i+1;j<arr.length;j++){

            if(arr[j]!=arr[i]){
                i++;
                arr[i]=arr[j];
            }
        }
        return i+1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("tell me the length of array :-");
        int n =sc.nextInt();



        System.out.println("tell the numbers:- ");
        int [] arr= IntStream.range(0,n).map(i->sc.nextInt()).toArray();

        int result= uniqueCheck(arr);

//        for(int val:result){
            System.out.println(result);
//        }
    }
}
