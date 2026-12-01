import java.util.HashMap;
import java.util.Scanner;

public class FirstNonRepeatingChar {

    public static char nonRepeatingChar(String word){
        String updatedWord=word.toLowerCase();

        char[] letters=updatedWord.toCharArray();
        char result='-';
        for(int i=0;i<letters.length;i++){
            boolean isUnique=true;
            for(int j=0;j<letters.length;j++){
                if(i!=j&&letters[i]==letters[j]){
                    isUnique=false;
                    break;
                }
            }
            if (isUnique){
                return letters[i];
            }
        }
        return result;
    }

    public static char nonrepeatChar(String word){
        HashMap<Character,Integer> map=new HashMap<>();
        char [] letters=word.toLowerCase().toCharArray();
        for(int i=0;i<letters.length;i++){
            map.put(letters[i],map.getOrDefault(letters[i],0)+1);

        }
        for(int i=0;i<word.length();i++){
            if(map.get(letters[i])==1){
                return letters[i];
            }
        }
        return '-';
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the first word:-");
        String word= sc.nextLine();

        char result=nonrepeatChar(word);
        System.out.println("the first non repeating char is :-"+result);

    }
}
