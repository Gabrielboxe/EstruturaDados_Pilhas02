package Resolucao;

import Estrutura.Pilha;
import java.util.Scanner;

public class HistoricoDeNavegacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pilha historico = new Pilha(10);

        System.out.println("### Histórico de Navegação ###");
        System.out.println("Digite o número do site, 'VOLTAR' ou 'SAIR'.");

        while (true) {
            System.out.print("> ");
            String entrada = sc.nextLine();

            if (entrada.equalsIgnoreCase("SAIR")) {
                break;
            }

            if (entrada.equalsIgnoreCase("VOLTAR")) {
                if (!historico.estaVazia()) {
                    System.out.println("Voltando para o site: " + (char) historico.remover());
                } else {
                    System.out.println("Nenhum site para voltar.");
                }
            } else {
                try {
                    int site = Integer.parseInt(entrada);
                    historico.adicionar(site);
                    System.out.println("Acessando site: " + site);
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Digite um número ou um comando.");
                } catch (RuntimeException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
        }
        sc.close();
        System.out.println("Programa de histórico de navegação encerrado.");
    }
}