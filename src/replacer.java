import java.util.Scanner;

public class replacer {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String sent = sc.nextLine();

        StringBuilder sb = new StringBuilder(sent);

        for(int i = 0; i < sb.length(); i++){
            if(sb.charAt(i) >= '0' && sb.charAt(i) <= '9'){
                sb.setCharAt(i, '*');
            }
        }
        System.out.print("Result: " + sb);
        sc.close();
    }
}
