package Resolucao;

import Estrutura.Pilha;
import java.util.Scanner;

public class EditorDeTexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pilha texto = new Pilha(100);

        System.out.println("### Editor de Texto Simples ###");
        System.out.println("Digite caracteres, 'BACKSPACE' para apagar, ou 'ENTER' para ver o texto.");

        while (true) {
            String entrada = sc.nextLine();

            if (entrada.equalsIgnoreCase("BACKSPACE")) {
                if (!texto.estaVazia()) {
                    texto.remover();
                    System.out.println("Caractere removido.");
                } else {
                    System.out.println("Não há nada para apagar.");
                }
            } else if (entrada.isEmpty()) {
                StringBuilder textoFinal = new StringBuilder();
                Pilha tempPilha = new Pilha(texto.tamanho());
                while (!texto.estaVazia()) {
                    tempPilha.adicionar((int) texto.remover());
                }

                while (!tempPilha.estaVazia()) {
                    char c = (char) tempPilha.remover();
                    textoFinal.append(c);
                    texto.adicionar((int) c);
                }

                System.out.println("Texto atual: " + textoFinal.toString());

            } else {
                for (int i = 0; i < entrada.length(); i++) {
                    try {
                        texto.adicionar((int) entrada.charAt(i));
                    } catch (RuntimeException e) {
                        System.out.println("Erro: " + e.getMessage());
                        break;
                    }
                }
                System.out.println("Caracteres adicionados.");
            }
        }
    }
}