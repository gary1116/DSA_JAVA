package BasicTraining;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BasicTraining {

    // 1. Factorial
    public static int fact(int n){
        int result=1;

        for(int i=1;i<=n;i++){
            result=result*i;
        }

        return result;
    }

    // 2. Fibonacci Series
    public static int[] fibonacci(int n){
        List<Integer> result= new ArrayList<>();

        if(n==2){
            result.add(0);
            result.add(1);
            return result.stream().mapToInt(Integer::intValue).toArray();

        } else if (n==1) {
            result.add(0);
            return result.stream().mapToInt(Integer::intValue).toArray();

        } else if (n == 0) {
            result.add(0);
            return result.stream().mapToInt(Integer::intValue).toArray();
        }

        result.add(0);
        result.add(1);

        for(int i=2;i<n;i++){
            result.add(result.getLast()+result.get(result.size()-2));
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    // 3. Nth Fibonacci Number
    public static int fibonacciNth(int n){
        if(n==0){
            return 0;
        }else if(n==1){
            return 1;
        }

        int first =0;
        int second=1;
        int next=0;

        for(int i=2;i<=n;i++){
            next=first+second;
            first=second;
            second=next;
        }

        return next;
    }

    // 4. Prime Number
    public static boolean checkPrime(int n){
        int count=0;

        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }

            if (count>2){
                return false;
            }
        }

        return true;
    }

    // 5. Prime Numbers in a Range
    public static int[] givePrimeRange(int start,int end){
        List<Integer> result= new ArrayList<Integer>();

        for(int i=start;i<=end;i++){
            int count=0;

            for(int j=1;j<=i;j++){
                if(i%j==0){
                    count++;
                }
            }

            if(count==2){
                result.add(i);
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    // 6. Palindrome Number
    public static boolean palindromeCheck(int num){
        int original=num;
        int reverse=0;

        while(num!=0){
            int res= num%10;
            reverse=reverse*10+res;
            num=num/10;
        }

        if(original==reverse){
            return true;
        }

        return false;
    }

    // 7. Palindrome String
    public static boolean checkString(String word){
        String clean=word.toLowerCase();

        if (word==null)
            return false;

        int left=0;
        int right =word.length()-1;

        while(left<right){
            if(clean.charAt(left)!=clean.charAt(right)){
                return false;
            }

            left++;
            right--;
        }

        return true;
    }


    // ==========================================
    // ADDITIONAL BASIC QUESTIONS
    // ==========================================


    // 8. Armstrong Number
    public static boolean checkArmstrong(int n){

        if(n < 0) return false;

        int original = n;
        int digits = String.valueOf(n).length();
        long sum = 0;

        while(n != 0){
            int digit = n % 10;
            sum += (long) Math.pow(digit, digits);
            n = n / 10;
        }

        return sum == original;
    }

    // 9. Reverse a Number
    public static long reverseNumber(int n){

        long reverse = 0;

        while(n != 0){
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }

        return reverse;
    }

    // 10. Reverse a String
    public static String reverseString(String word){

        StringBuilder result = new StringBuilder();

        for(int i = word.length() - 1; i >= 0; i--){
            result.append(word.charAt(i));
        }

        return result.toString();
    }

    // 11. Sum of Digits
    public static int sumOfDigits(int n){

        int sum = 0;

        while(n != 0){
            sum += Math.abs(n % 10);
            n = n / 10;
        }

        return sum;
    }

    // 12. Count Digits
    public static int countDigits(int n){

        if(n == 0) return 1;

        int count = 0;

        while(n != 0){
            count++;
            n = n / 10;
        }

        return count;
    }

    // 13. GCD / HCF - Euclidean Algorithm
    public static int gcd(int a, int b){

        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    // 14. LCM
    public static long lcm(int a, int b){

        if(a == 0 || b == 0) return 0;

        return (long) (a / gcd(a, b)) * b;
    }

    // 15. Perfect Number
    public static boolean checkPerfect(int n){

        if(n <= 1) return false;

        long sum = 0;

        for(int i = 1; i <= n / 2; i++){

            if(n % i == 0){
                sum += i;
            }
        }

        return sum == n;
    }


    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("========== INPUT ==========");

        System.out.printf("%-30s : ", "Enter a number (0-12)");
        int num = sc.nextInt();

        System.out.printf("%-30s : ", "Prime range start");
        int start = sc.nextInt();

        System.out.printf("%-30s : ", "Prime range end");
        int end = sc.nextInt();

        System.out.printf("%-30s : ", "Palindrome number");
        int checkPalindrome = sc.nextInt();

        sc.nextLine();

        System.out.printf("%-30s : ", "Palindrome string");
        String word = sc.nextLine();

        System.out.printf("%-30s : ", "Armstrong number");
        int armstrong = sc.nextInt();

        System.out.printf("%-30s : ", "Number for digit operations");
        int digitNumber = sc.nextInt();

        System.out.printf("%-30s : ", "First number for GCD/LCM");
        int a = sc.nextInt();

        System.out.printf("%-30s : ", "Second number for GCD/LCM");
        int b = sc.nextInt();

        System.out.printf("%-30s : ", "Perfect number");
        int perfect = sc.nextInt();


        // RESULTS

        System.out.println("\n========== RESULTS ==========");

        System.out.println("\n--- Mathematical Operations ---");

        System.out.printf("%-30s : %d%n",
                "Factorial", fact(num));

        System.out.printf("%-30s : %s%n",
                "Fibonacci Series",
                Arrays.toString(fibonacci(num)));

        System.out.printf("%-30s : %d%n",
                "Nth Fibonacci", fibonacciNth(num));


        System.out.println("\n--- Prime Numbers ---");

        System.out.printf("%-30s : %b%n",
                "Is Prime", checkPrime(num));

        System.out.printf("%-30s : %s%n",
                "Prime Numbers in Range",
                Arrays.toString(givePrimeRange(start, end)));


        System.out.println("\n--- Palindrome Operations ---");

        System.out.printf("%-30s : %b%n",
                "Palindrome Number",
                palindromeCheck(checkPalindrome));

        System.out.printf("%-30s : %b%n",
                "Palindrome String", checkString(word));


        System.out.println("\n--- Number and String Operations ---");

        System.out.printf("%-30s : %b%n",
                "Is Armstrong", checkArmstrong(armstrong));

        System.out.printf("%-30s : %d%n",
                "Reversed Number", reverseNumber(digitNumber));

        System.out.printf("%-30s : %s%n",
                "Reversed String", reverseString(word));

        System.out.printf("%-30s : %d%n",
                "Sum of Digits", sumOfDigits(digitNumber));

        System.out.printf("%-30s : %d%n",
                "Count of Digits", countDigits(digitNumber));


        System.out.println("\n--- GCD, LCM and Perfect Number ---");

        System.out.printf("%-30s : %d%n",
                "GCD / HCF", gcd(a, b));

        System.out.printf("%-30s : %d%n",
                "LCM", lcm(a, b));

        System.out.printf("%-30s : %b%n",
                "Is Perfect Number", checkPerfect(perfect));

        System.out.println("\n===================================");

        sc.close();
    }
}