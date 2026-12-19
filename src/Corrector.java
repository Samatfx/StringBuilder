public class Corrector {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder();
        sb.append("i like Pythin");
        sb.setCharAt(0, 'I');
        sb.setCharAt(11, 'o');
        System.out.println(sb);
    }
}
