public class RBTree {

    private RBNode raiz;

    // Construtor
    public RBTree() {
        raiz = null;
    }

    // Verifica se a árvore está vazia
    public boolean isEmpty() {
        return raiz == null;
    }

    // Inserção pelo RA
    public void inserir(Aluno valor) {

        // Cria o nó da árvore com o aluno
        RBNode folha = new RBNode(valor);
        folha.setLeft(null);
        folha.setRight(null);
        folha.setParent(null);
        folha.setColor(Color.RED); // todo novo nó entra vermelho

        // Se a árvore estiver vazia, raiz recebe o nó e fica preta
        if (isEmpty()) {
            raiz = folha;
            raiz.setColor(Color.BLACK);
            return;
        }

        RBNode aux = raiz;
        RBNode pai = null;

        // Percorre a árvore para achar a posição correta
        while (aux != null) {
            pai = aux;

            if (valor.getRA().compareTo(aux.getInfo().getRA()) == 0) {
                // RA repetido, não insere
                System.out.println("RA repetido: " + valor.getRA());
                return;
            } else if (valor.getRA().compareTo(aux.getInfo().getRA()) < 0) {
                aux = aux.getLeft();
            } else {
                aux = aux.getRight();
            }
        }

        // Conecta o novo nó ao pai
        folha.setParent(pai);
        if (valor.getRA().compareTo(pai.getInfo().getRA()) < 0) {
            pai.setLeft(folha);
        } else {
            pai.setRight(folha);
        }

        // Aqui viria o fixup da Red-Black
    }

    // Getter da raiz (útil para percursos)
    public RBNode getRaiz() {
        return raiz;
    }
}