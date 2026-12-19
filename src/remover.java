public class remover {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder();
        sb.append("Hello beautiful world");
        sb.delete(6, 15);
        System.out.println(sb);
    }
}
