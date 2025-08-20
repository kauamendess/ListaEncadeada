public class Main {
    public static void main(String[] args) {

        ListaEncadeada<Integer> lista = new ListaEncadeada<>();

        lista.adicionar(10);
        lista.adicionar(20);
        lista.adicionarInicio(5);
        lista.adicionarPosicao(1, 15);
        lista.exibir(); // Esperado: 5 -> 15 -> 10 -> 20 -> null

        lista.removerInicio();
        lista.exibir(); // Esperado: 15 -> 10 -> 20 -> null

        lista.removerFim();
        lista.exibir(); // Esperado: 15 -> 10 -> null

        lista.remover(0);
        lista.exibir(); // Esperado: 10 -> null
    }


    }

