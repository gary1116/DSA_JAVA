import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class IntersectionOfTwo {


    public static int [] doingIntersectionOfTwo(int [] arr1,int [] arr2){
        List<Integer> list =new ArrayList<>();
        int j=0;
        int i=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]==arr2[j]){
                list.add(arr1[i]);
                i++;
                j++;
            } else if (arr1[i]<arr2[j] ) {
                i++;

            }else{
                j++;
            }
        }
        return list.stream().mapToInt(Integer::intValue).toArray();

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

        int [] result= doingIntersectionOfTwo(arr,arr2);

        for(int i:result){
            System.out.println(i);
        }


    }

}


