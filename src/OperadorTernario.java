
public class OperadorTernario {
    public static void main(String[] args) {
        int n1, n2, r, s;
        n1 = 14;
        n2 = 8;
        r = (n1>n2)?n1:n2; //se n1 for maior que n2, r recebe n1, senão r recebe n2
        s = (n1>n2)?n1+n2:n1-n2; //se n1 for maior que n2, s recebe a soma de n1 e n2, senão s recebe a subtração de n1 por n2
        System.out.println(r);
        System.out.println(s);
    }
}