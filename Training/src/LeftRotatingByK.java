import java.util.Scanner;

public class LeftRotatingByK {

    public static int [] leftRotatorByK(int [] arr, int k){
        if(k>arr.length){
            k=k%arr.length;
        }
        int []result= new int[k];

        for(int i=0;i<result.length;i++){
            result[i]=arr[i];
        }
        for(int i=k;i<arr.length;i++){
            arr[i-k]=arr[i];
        }
        for(int i=0;i<result.length;i++){
            arr[arr.length-k+1]=result[i];
        }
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

        System.out.println("enter the amount of times you want it to left rotate it:-");
        int k= sc.nextInt();

        int [] result= leftRotatorByK(arr,k);
        for(int i:result){
            System.out.println(i);
        }
    }
}
