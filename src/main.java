import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira a operação que você deseja fazer: \n" +
                "1 - Ordenar uma lista de números em ordem crescente \n" +
                "2 - Inserir um nome e saber quantas vogais tem nele \n" +
                "3 - Multiplicar pares e potencializar ímpares de um vetor \n" +
                "4 - Inverter uma palavra \n" +
                "Caso qualquer número seja inserido, o programa reiniciará.");
        int escolha = input.nextInt();
        if (escolha == 1) {
            ordenarCrescente();
        } else if (escolha == 2) {
            nomeVogais();
        } else if (escolha == 3) {
            multiplicar();
        } else if (escolha == 4) {
            inverterNome();
        } else {
            return;
        }
        input.close();


    }

    private static void ordenarCrescente(){
        Scanner input = new Scanner(System.in);
        System.out.println("Por favor, insira quantos itens você quer em seu array?");
        int comprimentoVetor =  input.nextInt();
        int vetor[] = new int[comprimentoVetor];

        for (int i = 0; i < comprimentoVetor; i++) {
            System.out.println("Digite o valor " + i + " do seu vetor:");
            vetor[i] = input.nextInt();
        }

        for (int i = 0; i < comprimentoVetor; i++) {
            for (int j = i; j < comprimentoVetor; j++) {
                if (vetor[j] < vetor[i]) {
                    int aux = vetor[i];
                    vetor[i] = vetor[j];
                    vetor[j] = aux;
                }
            }
        }
        System.out.println("Em ordem crescente, sua array ficou assim:");
        exibeVetor(vetor);
        input.close();
    }

    private static void nomeVogais(){
        Scanner input = new Scanner(System.in);
        System.out.println("Nos diga seu nome:");
        String nome = input.nextLine();
        int vogais = 0;
        String nomeMinusculo = nome.toLowerCase();
        for (int i = 0; i < nomeMinusculo.length(); i++){
            char c = nomeMinusculo.charAt(i);
            if (c == 'a' | c == 'e' | c == 'i' | c == 'o' | c == 'u') {
                vogais++;
            }
        }
        System.out.println("O nome " + nome + " possui " + vogais + " vogais");
        input.close();
    }

    private static void multiplicar(){
        Scanner input = new Scanner(System.in);
        System.out.println("Por favor, insira quantos itens você quer em seu array?");
        int comprimentoVetor =  input.nextInt();
        int vetor[] = new int[comprimentoVetor];

        for (int i = 0; i < comprimentoVetor; i++) {
            System.out.println("Digite o valor " + i + " do seu vetor:");
            vetor[i] = input.nextInt();
        }

        for (int i = 0; i < comprimentoVetor; i++) {
            int parImpar = vetor[i] % 2;
            if (parImpar == 0) {
                vetor[i] = vetor[i] * 2;
            } else {
                double resultado = Math.pow(vetor[i], 2);
                vetor[i] = (int) resultado;
            }
        }
        System.out.println("Seu vetor calculado pela função de multiplicar pares e potencializar ímpares é:");
        exibeVetor(vetor);
        input.close();
    }

    private static void inverterNome(){
        Scanner input = new Scanner(System.in);
        System.out.println("Nos diga uma palavra:");
        String nome = input.nextLine();
        String nomeInvertido = new StringBuilder(nome).reverse().toString();
        System.out.println("A sua palavra invertida é: " + nomeInvertido);
        input.close();
    }

    private static void exibeVetor(int[] vetor) {
        for (int i = 0; i<vetor.length; i++) {
            System.out.println(vetor[i]);
        }
    }
}
