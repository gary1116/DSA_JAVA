import java.util.Scanner;

public class MaxConsOne {


    public static int maxOnes(int [] arr){
        int result=0;
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                count++;
            }else{
            count=0;
            }
            result=Math.max(count,result);
        }
        return result;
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


        int result= maxOnes(arr);
        System.out.println("the second max value from array is :-"+result);
    }
}
