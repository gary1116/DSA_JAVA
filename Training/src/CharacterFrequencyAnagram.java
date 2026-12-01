import java.util.HashMap;
import java.util.Scanner;

public class CharacterFrequencyAnagram {

    public static boolean charFrequency(String word1,String word2){

        if(word1.length()!=word2.length()){
            return false;
        }

        char [] letter1=word1.toCharArray();
        char [] letter2=word2.toCharArray();

        HashMap<Character,Integer> map= new HashMap<>();

        for(int i=0;i<letter1.length;i++){
            map.put(letter1[i],map.getOrDefault(letter1[i],0)+1);
        }

        for(int i = 0; i < letter2.length; i++){
            map.put(letter2[i], map.getOrDefault(letter2[i], 0) - 1);
        }

        for(int value : map.values()){
            if(value != 0){
                return false;
            }
        }

        return true;
    }

    public static boolean charFrequencyCheck(String word1,String word2){

        HashMap<Character,Integer> map=new HashMap();

        if(word1.length()!=word2.length()){
            return false;
        }

        for(int i=0;i<word1.length();i++){
            char c1=word1.charAt(i);
            char c2 =word2.charAt(i);
            map.put(c1,map.getOrDefault(c1,0)+1);
            map.put(c2,map.getOrDefault(c2,0)-1);

        }
        for(int value:map.values()){
            if(value!=0){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the first word:-");
        String word1= sc.nextLine();
        System.out.println("enter the Second word:-");
        String word2= sc.nextLine();

        boolean result=charFrequency(word1,word2);
        System.out.println("is it valid anagram?:- "+result);

    }
}
