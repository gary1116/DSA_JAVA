import java.util.ArrayList;
import java.util.List;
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

    public static int[] doingUnionOfTwo(int[] arr1, int[] arr2){

        List<Integer> list = new ArrayList<>();

        int i = 0;
        int j = 0;

        while(i < arr1.length && j < arr2.length){

            if(arr1[i] < arr2[j]){

                if(list.isEmpty() || list.get(list.size()-1) != arr1[i]){
                    list.add(arr1[i]);
                }
                i++;

            }else if(arr2[j] < arr1[i]){

                if(list.isEmpty() || list.get(list.size()-1) != arr2[j]){
                    list.add(arr2[j]);
                }
                j++;

            }else{

                if(list.isEmpty() || list.get(list.size()-1) != arr1[i]){
                    list.add(arr1[i]);
                }
                i++;
                j++;
            }
        }

        while(i < arr1.length){

            if(list.isEmpty() || list.get(list.size()-1) != arr1[i]){
                list.add(arr1[i]);
            }
            i++;
        }

        while(j < arr2.length){

            if(list.isEmpty() || list.get(list.size()-1) != arr2[j]){
                list.add(arr2[j]);
            }
            j++;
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

        int [] result= doingUnionOfTwo(arr,arr2);

        for(int i:result){
            System.out.println(i);
        }


    }
}
