import java.util.Scanner;

public class textEditor {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        StringBuilder sb = new StringBuilder("Hello");
        boolean editor = true;
        do{
            System.out.println("===== TEXT EDITOR ======\n1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");

            System.out.println("Choose 1-6: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Text to add: ");
                    String append = sc.nextLine();
                    sb.append(append);
                    break;
                case 2:
                    System.out.print("Tell the position: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    if(n >= 0 && n <= sb.length()){
                        System.out.print("Tell the word: ");
                        String word = sc.nextLine();
                        sb.insert(n, word);
                    }
                    else{
                        System.out.println("Invalid position!");
                    }
                    break;

                case 3:
                    System.out.println("Tell the index: ");
                    int i = sc.nextInt();
                    if(i >= 0 && i < sb.length()){
                        sb.deleteCharAt(i);
                    }
                    else{
                        System.out.println("Invalid index");
                    }
                    break;
                case 4:
                    sb.reverse();
                    System.out.println("Reversed: " + sb);
                    break;
                case 5:
                    System.out.println(sb);
                    break;
                case 6:
                    System.out.println("Good bye");
                    editor = false;
                    break;
                default:
                    System.out.println("Invalid number!");
                    break;
            }
        }while (editor);
        sc.close();
    }
}
