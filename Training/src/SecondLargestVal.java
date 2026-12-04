import java.util.Scanner;

public class SecondLargestVal {

    public static int secondMaxValueFromArr(int[] arr){
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;

        if(arr.length<2){
            return -1;
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                secondMax=max;
                max=arr[i];
            } else if (arr[i]>secondMax && arr[i]<max) {
                secondMax=arr[i];
            }
        }
        return secondMax;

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


        int result= secondMaxValueFromArr(arr);
        System.out.println("the second max value from array is :-"+result);
    }
}
