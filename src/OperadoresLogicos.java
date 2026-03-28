public class OperadoresLogicos {
    public static void main(String[] args) {
        /** && | .E. | true && false | false
         *  || | .OU. | false || true | true
         *  !  | .NAO. | !true | false
         *  ^ | .XOU. | true ^ false | true
         */
        //tabela verdade do operador && (E)
        System.out.println("Tabela verdade do operador && (E)");
        System.out.println("true && true: " + (true && true));
        System.out.println("true && false: " + (true && false));
        System.out.println("false && true: " + (false && true));
        System.out.println("false && false: " + (false && false));
        //tabela verdade do operador || (OU)
        System.out.println("Tabela verdade do operador || (OU)");
        System.out.println("true || true: " + (true || true));
        System.out.println("true || false: " + (true || false));
        System.out.println("false || true: " + (false || true));
        System.out.println("false || false: " + (false || false));
        //tabela verdade do operador ! (NAO)
        System.out.println("Tabela verdade do operador ! (NAO)");
        System.out.println("!true: " + (!true));
        System.out.println("!false: " + (!false));
        //tabela verdade do operador ^ (XOU)
        System.out.println("Tabela verdade do operador ^ (XOU)");
        System.out.println("true ^ true: " + (true ^ true));
        System.out.println("true ^ false: " + (true ^ false));
        System.out.println("false ^ true: " + (false ^ true));
        System.out.println("false ^ false: " + (false ^ false));

    }
}
