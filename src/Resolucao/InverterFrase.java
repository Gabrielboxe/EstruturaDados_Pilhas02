package Resolucao;

import Estrutura.PilhaEncadeada;
import java.util.Scanner;

public class InverterFrase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PilhaEncadeada pilhaEncadeada = new PilhaEncadeada();

        System.out.println("Digite uma frase para inverter:");
        String fraseOriginal = sc.nextLine();

        for (int i = 0; i < fraseOriginal.length(); i++) {
            pilhaEncadeada.adicionar((int) fraseOriginal.charAt(i));
        }

        StringBuilder fraseInvertida = new StringBuilder();
        while (!pilhaEncadeada.estaVazia()) {
            fraseInvertida.append((char) pilhaEncadeada.remover());
        }

        System.out.println("Frase Original: " + fraseOriginal);
        System.out.println("Frase Invertida: " + fraseInvertida.toString());

        sc.close();
    }
}