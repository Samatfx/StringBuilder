import java.util.Scanner;

public class Reverser {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Input a word: ");
        StringBuilder sb = new StringBuilder(sc.nextLine());
        System.out.println("Entered word: " + sb);
        sb.reverse();
        System.out.println( "Reversed: " + sb);
    }
}
