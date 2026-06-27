package helder.devdojo.maratonajava.introducao;

public class Aula04Operadores {
    public static void main(String[] args) {
        // + - / *
        double numero01 = 10;
        double numero02 = 20;
        double resultado = numero01 / numero02;
        System.out.println("Valor " + resultado);

        // % resto
        int resto = 21 % 7;
        System.out.println(resto);

        // "< > menor e maior <= menor igual >= maior igual == comparaçao != diferente" sempre retrnam valor booleano

        boolean isDezMenorQueVinte = numero01 < numero02;
        boolean isDezMaiorQueVinte = numero01 > numero02;
        boolean isDezIgualAVinte = numero01 == numero02;
        boolean isDezIgualDez = numero01 == numero01;
        boolean isDezDiferenteDez = numero01 != numero02;

        System.out.println("isDezMaiorQueVinte " +  isDezMaiorQueVinte);
        System.out.println("isDezMaiorQueVinte " + isDezMenorQueVinte);
        System.out.println("isDezIgualAVinte " + isDezIgualAVinte);
        System.out.println("isDezIgualDez " + isDezIgualDez);
        System.out.println("isDezDiferenteDez " + isDezDiferenteDez);

        // Operadores logiicos "&&" = (AND)   || = (or) ! sempre devolve um valor booleano
        int idade = 35;
        float salario = 3500F;
        boolean isDentroDaLei = idade >= 30 && salario >= 4612;
        boolean isDentroDaLeiMenorQueTrinta = idade < 30 && salario >= 3381;

        System.out.println("isDentroDaLei " + isDentroDaLei);
        System.out.println(isDentroDaLeiMenorQueTrinta);

        // or

        double valorTotalContaCorrente = 200;
        double valorTotalContaPoupanca = 10000;
        float valorPlayStation = 5000F;
        boolean isPlayStation5Compravel = valorTotalContaCorrente >= valorPlayStation || valorTotalContaPoupanca >= valorPlayStation;
        System.out.println("O play é compravel: " + isPlayStation5Compravel);

        // Operadores de atribuiçao ( = += -= /= /= %=)
        double bonus = 1800; // 1800
        bonus += 1000; // 2800
        bonus -= 1000; // 1800
        bonus *= 2; // 3600
        bonus /= 2; //1800
        bonus %= 2; // 0.0

        System.out.println(bonus);

        //
        int contador = 0;
        contador++; // contador = contador + 1
        contador--;
        ++contador;

        int contador2 = 0;
        System.out.println(contador2++); // 0
        System.out.println(++contador2); // 2
        System.out.println("contador " + contador);
    }
}
