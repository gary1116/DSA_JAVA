import java.util.Scanner;

public class LeftRotatingOne {

    public static int [] leftRotator(int [] arr){
        int one=arr[0];
        for(int i=1;i<arr.length;i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=one;
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the length of array:-");
        int len= sc.nextInt();
        System.out.println("enter the values of array:- ");
        int [] arr=new int[len];
        for(int i=0;i<len;i++){
            arr[i]=sc.nextInt();
        }


        int [] result= leftRotator(arr);
        for(int i:result){
            System.out.println(i);
        }
    }
}
