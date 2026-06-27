package helder.devdojo.maratonajava.introducao;

public class Aula02TiposPrimitivos {
    public static void main(String[] args) {
        // int, double, float, char, short, long, boolean
        int idade = 10;
        long numeroGrande = 1000000000L;
        double salaryDouble = 2000.0;
        float salaryFloat = 2500.0f;
        byte idadeByte = 10;
        short idadeShort = 32000;
        boolean verdadeiro = true;
        boolean falso = false;
        char caractere = '\u0041';
        String nome = "Hélder";

        System.out.println("A idade é " + idade + " anos");
        System.out.println(falso);
        System.out.println("char " + caractere);
        System.out.printf("oi meu nome é " + nome);
    }
}
