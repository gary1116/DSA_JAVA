import java.util.Scanner;

public class Palindrome {

    public static boolean isItPalindrome(int n){
        int original=n;
        int sum=0;

        if(n<0){
            return false;
        }
        while(n>0){
            int temp=n%10;
            sum=sum*10+temp;
            n=n/10;
        }
        if(original==sum){
            return true;
        }

        return false;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("tell me the number you want to check palindrome of :-");
        int n = sc.nextInt();
        boolean result= isItPalindrome(n);
        System.out.println("is it a palindrome? "+ result);
    }
}
