import java.util.Scanner;

public class spaceRemover {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter sentence: ");
        String sent = sc.nextLine();

        StringBuilder sb = new StringBuilder(sent);
        for(int i = sent.length() - 1; i >= 0; i-- ){
            if (sb.charAt(i) == ' ') {

                sb.deleteCharAt(i);
            }
        }

        System.out.println("Result: " + sb);
        sc.close();
    }
}
