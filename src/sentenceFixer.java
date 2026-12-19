public class sentenceFixer {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder();
            sb.append("I love programming");
            sb.insert(7, "Java ");
        System.out.println(sb);
    }
}
