package Estrutura;

public class PilhaEncadeada implements IEstruturaDeDados {

    private static class Node {
        int valor;
        Node proximo;

        Node(int valor) {
            this.valor = valor;
            this.proximo = null;
        }
    }

    private Node topo;
    private int tamanho;

    public PilhaEncadeada() {
        this.topo = null;
        this.tamanho = 0;
    }

    @Override
    public void adicionar(int valor) { // push()
        Node novo = new Node(valor);
        novo.proximo = topo;
        topo = novo;
        tamanho++;
    }

    @Override
    public char remover() {
        if (estaVazia()) {
            throw new RuntimeException("A pilha está vazia!");
        }
        int valor = topo.valor;
        topo = topo.proximo;
        tamanho--;
        return (char) valor;
    }

    @Override
    public int tamanho() {
        return tamanho;
    }

    @Override
    public boolean estaVazia() {
        return topo == null;
    }

    public int peek() {
        if (estaVazia()) {
            throw new RuntimeException("A pilha está vazia!");
        }
        return topo.valor;
    }
}