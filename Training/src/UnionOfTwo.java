import java.util.Scanner;
import java.util.TreeSet;

public class UnionOfTwo {

    public static int[] unionIt(int [] arr1, int []arr2){
        TreeSet<Integer> set= new TreeSet<>();
        for(int i=0;i< arr1.length;i++){
            set.add(arr1[i]);
        }
        for(int i=0;i<arr2.length;i++){
            set.add(arr2[i]);
        }
        return set.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the length of array1:-");
        int len= sc.nextInt();
        System.out.println("enter the values of array1:- ");
        int [] arr=new int[len];
        for(int i=0;i<len;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("enter the length of array2:-");
        int len2= sc.nextInt();
        System.out.println("enter the values of array2:- ");
        int [] arr2=new int[len2];
        for(int i=0;i<len2;i++){
            arr2[i]=sc.nextInt();
        }

        int [] result= unionIt(arr,arr2);

        for(int i:result){
            System.out.println(i);
        }


    }
}
