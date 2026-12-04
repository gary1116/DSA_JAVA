import java.util.Scanner;

public class LinearSearch {

    public static int linearSearching(int[]arr, int k){
        int result=-1;
        for(int i =0;i<arr.length;i++){
            if(arr[i]==k){
                result=i;
                break;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the length of array:-");
        int len= sc.nextInt();
        System.out.println("enter the values of array:-");
        int [] arr=new int[len];
        for(int i=0;i<len;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Enter the target you want to find");
        int k =sc.nextInt();

        int result= linearSearching(arr,k);
        System.out.println("the target is at index :-"+result);
    }
}
