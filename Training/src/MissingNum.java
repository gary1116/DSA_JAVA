import java.util.Scanner;

public class MissingNum {

    public static int checkMissingNum(int [] arr){
        int [] testArr= new int[arr.length+1];

        for(int i=0;i<arr.length;i++){

            testArr[arr[i]]=1;

        }
        for(int i=1;i<testArr.length;i++){
            if(testArr[i]==0){
                return i;
            }
        }
        return -1;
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


        int resultInt=checkMissingNum(arr);

        System.out.println(resultInt);

    }
}


