import java.util.Scanner;
public class TwistedPrime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Twisted(n);
    }
    public static void Twisted(int n){
        int count1=0;
        int count2=0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                count1++;
            }
        }
        int reversed = 0;
        while (n != 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }

        for (int i = 1; i <=reversed; i++) {
            if (reversed % i == 0) {
                count2++;
            }
        }
        if(count1>0 && count2>0){
            System.out.println("Twisted Prime");
        }
        else{
            System.out.println( "Not Twisted Prime");
        }

    }
}