import java.util.Scanner;
import java.util.stream.IntStream;

public class ZeroOneTwo {

    public static int[] sort012(int [] arr){
        int count0=0;
        int count1=0;
        int count2=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                count0++;
            } else if (arr[i]==1) {
                count1++;
            }else{
                count2++;
            }

        }
        for(int i=0;i<count0;i++){
            arr[i]=0;
        }
        for(int i=count0;i<count0+count1;i++){
            arr[i]=1;
        }
        for(int i=count0+count1;i< arr.length;i++){
            arr[i]=2;
        }
        return arr;
    }

    public static int[] sort012Test(int[] arr){

        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while(mid <= high){

            if(arr[mid] == 0){

                int temp=arr[low];
                arr[low]=arr[mid];
                arr[mid]=temp;
                low++;
                mid++;

            }else if(arr[mid] == 1){

               mid++;

            }else{

                int temp=arr[high];
                arr[high]=arr[mid];
                arr[mid]=temp;
                high--;

            }
        }

        return arr;
    }


    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the length of array:-");
        int len=sc.nextInt();
        System.out.println("Enter the value:-");
        int arr[]= IntStream.range(0,len)
                .map(i->sc.nextInt())
                .toArray();
        int []result=sort012Test(arr);
        System.out.println("the numbers are:- ");
        for(int num:result){
            System.out.println(num);
        }
    }
}
