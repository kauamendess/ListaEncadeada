public class ListaEncadeada<T> {
    private No<T> inicio;
    private No<T> ultimo;
    private int tamanho = 0;

    public int getTamanho() {
        return tamanho;
    }

    // Adicionar no início
    public void adicionarInicio(T elemento) {
        if (this.tamanho == 0) {
            No<T> novoNo = new No<>(elemento);
            this.inicio = novoNo;
            this.ultimo = novoNo;
        } else {
            No<T> novoNo = new No<>(elemento, this.inicio);
            this.inicio = novoNo;
        }
        this.tamanho++;
    }

    // Adicionar no final
    public void adicionar(T elemento) {
        No<T> novoNo = new No<>(elemento);
        if (tamanho == 0) {
            this.inicio = novoNo;
            this.ultimo = novoNo;
        } else {
            this.ultimo.setProximo(novoNo);
            this.ultimo = novoNo;
        }
        this.tamanho++;
    }

    // Adicionar em uma posição específica
    public void adicionarPosicao(int posicao, T elemento) {
        if (posicao < 0 || posicao > tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida");
        }

        if (posicao == 0) {
            adicionarInicio(elemento);
        } else if (posicao == tamanho) {
            adicionar(elemento);
        } else {
            No<T> anterior = this.inicio;
            for (int i = 0; i < posicao - 1; i++) {
                anterior = anterior.getProximo();
            }
            No<T> novoNo = new No<>(elemento, anterior.getProximo());
            anterior.setProximo(novoNo);
            this.tamanho++;
        }
    }

    // Buscar nó por posição
    public No<T> buscaNo(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida");
        }

        No<T> atual = this.inicio;
        for (int i = 0; i < posicao; i++) {
            atual = atual.getProximo();
        }

        return atual;
    }

    // Remover do início
    public void removerInicio() {
        if (tamanho == 0) return;

        this.inicio = this.inicio.getProximo();
        this.tamanho--;

        if (tamanho == 0) {
            this.ultimo = null;
        }
    }

    // Remover do fim
    public void removerFim() {
        if (tamanho == 0) return;

        if (tamanho == 1) {
            this.inicio = null;
            this.ultimo = null;
        } else {
            No<T> penultimo = this.inicio;
            for (int i = 0; i < tamanho - 2; i++) {
                penultimo = penultimo.getProximo();
            }
            penultimo.setProximo(null);
            this.ultimo = penultimo;
        }

        this.tamanho--;
    }

    // Remover por posição
    public void remover(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida");
        }

        if (posicao == 0) {
            removerInicio();
        } else if (posicao == tamanho - 1) {
            removerFim();
        } else {
            No<T> anterior = this.inicio;
            for (int i = 0; i < posicao - 1; i++) {
                anterior = anterior.getProximo();
            }
            No<T> noRemover = anterior.getProximo();
            anterior.setProximo(noRemover.getProximo());
            this.tamanho--;
        }
    }

    // Exibir elementos da lista
    public void exibir() {
        No<T> atual = this.inicio;
        while (atual != null) {
            System.out.print(atual.getElemento() + " -> ");
            atual = atual.getProximo();
        }
        System.out.println("null");
    }
}
