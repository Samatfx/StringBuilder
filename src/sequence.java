import java.util.Scanner;

public class sequence {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Write n integer: ");
        int n = sc.nextInt();
        StringBuilder sb = new StringBuilder(sc.nextLine());

        if(n > 0){
            for(int i = 1; i < n + 1; i++){
                sb.append(i);
                if(i < n){
                    sb.append(',');
                }
            }
        }
        else{
            System.out.println("Invalid number!");
        }
        System.out.println(sb);
        sc.close();
    }
}
