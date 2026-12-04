import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class LongestSubString {

    public static int subStringCheck(String word){
        int max=0;
        char []letters=word.toCharArray();
        for(int i=0;i<letters.length;i++){
            int count=0;
            HashSet<Character> set=new HashSet<>();
            for(int j=i;j<letters.length;j++){
                if(set.contains(letters[j])){
                    break;
                }else{
                    set.add(letters[j]);
                    count++;
                    max=Math.max(count,max);
                }
            }
        }
        return max;
    }

    public static int substringCount(String word){
        int max=0;
        char [] letters=word.toCharArray();
        int left=0;
        HashSet<Character> set=new HashSet<>();

        for(int right=0;right<letters.length;right++){
            while(set.contains(letters[right])){
                set.remove(letters[right]);
                left++;
            }
            set.add(letters[right]);
            max=Math.max(max,set.size());
        }
        return max;

    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the word:-");
        String word= sc.nextLine();
        int result=subStringCheck(word);
        int result2= substringCount(word);
        System.out.println(result);
        System.out.println(result2);

    }
}
