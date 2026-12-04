import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class MaximumVowels {

    public static int subStringCheckForVowels(String word, int k){
        HashSet<Character> set= new HashSet<>(Arrays.asList('a','e','i','o','u'));
        char [] letters=word.toCharArray();
        int result=0;
        for(int i=0;i<=letters.length-k;i++){
            int count=0;
            for(int j=i;j<i+k;j++) {
                if (set.contains(letters[j])) {
                    count++;

                }
            }
            result=Math.max(count,result);
        }


        return result;

    }

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        System.out.println("enter the word:-");
        String word= sc.nextLine();
        System.out.println("in how many continuous letters you want it? :-");
        int k=sc.nextInt();
        int result=subStringCheckForVowels(word,k);
        System.out.println(result);
    }
}
