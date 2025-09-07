package Resolucao;
import Estrutura.PilhaEncadeada;
import java.util.Scanner;

public class BalanceamentoParenteses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma expressão matemática para verificar os parênteses:");
        String expressao = sc.nextLine();

        if (verificarBalanceamento(expressao)) {
            System.out.println("A expressão está balanceada.");
        } else {
            System.out.println("A expressão NÃO está balanceada.");
        }

        sc.close();
    }

    public static boolean verificarBalanceamento(String expressao) {
        PilhaEncadeada pilha = new PilhaEncadeada();

        for (int i = 0; i < expressao.length(); i++) {
            char caractere = expressao.charAt(i);

            if (caractere == '(') {
                pilha.adicionar((int) caractere);
            } else if (caractere == ')') {
                if (pilha.estaVazia()) {
                    return false;
                }
                pilha.remover();
            }
        }

        return pilha.estaVazia();
    }
}