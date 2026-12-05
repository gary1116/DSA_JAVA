import java.util.Scanner;

public class MovingZeroes {

    public static int[] movingItRight(int [] arr){
       int i=0;
       for(int j=0;j<arr.length;j++){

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
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the length of array:-");
        int len= sc.nextInt();
        System.out.println("enter the values of array:- ");
        int [] arr=new int[len];
        for(int i=0;i<len;i++){
            arr[i]=sc.nextInt();
        }


        int [] result= movingItRight(arr);
        for(int i:result){
            System.out.println(i);
        }
    }
}
