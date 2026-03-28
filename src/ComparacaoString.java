public class ComparacaoString {
    public static void main(String[] args) {
        String nome1 = "Gustavo";
        String nome2 = "Gustavo";
        String nome3 = new String("Gustavo"); //foi instanciado utilizando a clausula new, então nao tem tecnicamente a mesma estrutura de nome1 e nome2, mesmo que o conteudo seja igual
        String res;
        res = (nome1 == nome2)?"igual":"diferente";
        System.out.println(res);
        res = (nome1 == nome3)?"igual":"diferente";
        System.out.println(res);
        res = (nome1.equals(nome3))?"igual":"diferente"; //para comparar o conteudo de uma string, deve-se utilizar o metodo equals
        System.out.println(res);
        //para objetos, em vez de utilizar o ==, deve-se utilizar o metodo equals para comparar o conteudo dos objetos, pois o operador == compara a referencia de memoria dos objetos, ou seja, se eles estao apontando para o mesmo local na memoria, e nao o conteudo dos objetos
    }
}
