import java.util.LinkedHashSet;
import java.util.Scanner;

public class RemovingDuplicates {

    public static int [] removeDuplicate(int [] arr) {
    LinkedHashSet<Integer> set=new LinkedHashSet<>();

    for(int i=0;i<arr.length;i++){
        set.add(arr[i]);
    }
    return set.stream().mapToInt(Integer::intValue).toArray();
    }

    public static int removingDuplicatesUltra(int [] arr){
        int i=0;
        for(int j=1;j<arr.length;j++){
            if (arr[i]!=arr[j]){
                i++;
                arr[i]=arr[j];

            }

        }
        return i+1;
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


//        int [] result= removeDuplicate(arr);
//        for(int i:result){
//            System.out.println(i);
//        }

        int resultInt=removingDuplicatesUltra(arr);

    System.out.println(resultInt);

    }
}


