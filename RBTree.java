import java.util.LinkedList;
import java.util.Queue;


public class RBTree {

    private RBNode raiz;

    public RBTree() {
        raiz = null;
    }

    public boolean isEmpty() {
        return raiz == null;
    }

    // ============ ROTAÇÕES ============

    private void rotacaoEsquerda(RBNode x) {

        RBNode y = x.getRight();

        x.setRight(y.getLeft());

        if (y.getLeft() != null) {
            y.getLeft().setParent(x);
        }

        y.setParent(x.getParent());

        if (x.getParent() == null) {
            raiz = y;
        } 
        else if (x == x.getParent().getLeft()) {
            x.getParent().setLeft(y);
        } 
        else {
            x.getParent().setRight(y);
        }

        y.setLeft(x);
        x.setParent(y);
    }

    private void rotacaoDireita(RBNode y) {

        RBNode x = y.getLeft();

        y.setLeft(x.getRight());

        if (x.getRight() != null) {
            x.getRight().setParent(y);
        }

        x.setParent(y.getParent());

        if (y.getParent() == null) {
            raiz = x;
        } 
        else if (y == y.getParent().getRight()) {
            y.getParent().setRight(x);
        } 
        else {
            y.getParent().setLeft(x);
        }

        x.setRight(y);
        y.setParent(x);
    }

    // ============ INSERÇÃO ============

    public void inserir(Aluno valor) {

        RBNode folha = new RBNode(valor);
        folha.setLeft(null);
        folha.setRight(null);
        folha.setParent(null);
        folha.setColor(Color.RED);

        if (isEmpty()) {
            raiz = folha;
            raiz.setColor(Color.BLACK);
            return;
        }

        RBNode aux = raiz;
        RBNode pai = null;

        while (aux != null) {

            pai = aux;

            if (valor.getRa().compareTo(aux.getInfo().getRa()) == 0) {
                System.out.println("Ra repetido: " + valor.getRa());
                return;
            } 
            else if (valor.getRa().compareTo(aux.getInfo().getRa()) < 0) {
                aux = aux.getLeft();
            } 
            else {
                aux = aux.getRight();
            }
        }

        folha.setParent(pai);

        if (valor.getRa().compareTo(pai.getInfo().getRa()) < 0) {
            pai.setLeft(folha);
        } 
        else {
            pai.setRight(folha);
        }

        fixInsert(folha);
    }

    // ============ FIX INSERT ============

    private void fixInsert(RBNode node) {

        while (node != raiz && node.getParent() != null && node.getParent().getColor() == Color.RED){

            RBNode pai = node.getParent();
            RBNode avo = pai.getParent();

            if (pai == avo.getLeft()) {

                RBNode tio = avo.getRight();

                if (tio != null && tio.getColor() == Color.RED) {

                    pai.setColor(Color.BLACK);
                    tio.setColor(Color.BLACK);
                    avo.setColor(Color.RED);

                    node = avo;
                } 
                else {

                    if (node == pai.getRight()) {
                        node = pai;
                        rotacaoEsquerda(node);
                    }

                    pai.setColor(Color.BLACK);
                    avo.setColor(Color.RED);
                    rotacaoDireita(avo);
                }

            } 
            else {

                RBNode tio = avo.getLeft();

                if (tio != null && tio.getColor() == Color.RED) {

                    pai.setColor(Color.BLACK);
                    tio.setColor(Color.BLACK);
                    avo.setColor(Color.RED);

                    node = avo;
                } 
                else {

                    if (node == pai.getLeft()) {
                        node = pai;
                        rotacaoDireita(node);
                    }

                    pai.setColor(Color.BLACK);
                    avo.setColor(Color.RED);
                    rotacaoEsquerda(avo);
                }
            }
        }

        raiz.setColor(Color.BLACK);
    }

    // ============ BUSCA ============

    public Aluno buscar(String ra) {

        RBNode aux = raiz;

        while (aux != null) {

            if(ra.compareTo(aux.getInfo().getRa()) == 0){

                return aux.getInfo();
            }
            else if (ra.compareTo(aux.getInfo().getRa()) < 0){
                aux = aux.getLeft();
            }
            else {
                aux = aux.getRight();
            }
        }

        return null;
    }

    // ============ ALTERAR ============

    public void alterarAluno(String ra, double media, int faltas) {

        Aluno a = buscar(ra);

        if (a != null) {
            a.setMedia(media);
            a.setFaltas(faltas);
        } 
        else {
            System.out.println("Aluno não encontrado: " + ra);
        }
    }

    // ============ EM ORDEM ============

    public void emOrdem(RBNode no) {

        if (no != null) {

            emOrdem(no.getLeft());

            System.out.println(
                "(" + no.getInfo() + ", " + no.getColor() + ")"
            );

            emOrdem(no.getRight());
        }
    }

    // ============ POR NÍVEL ============

    public void porNivel() {

        Queue<RBNode> fila = new LinkedList<>();
        fila.add(raiz);

        while (!fila.isEmpty()) {

            RBNode atual = fila.poll();

            if (atual != null) {

                System.out.print(
                    "(" + atual.getInfo() + ", " + atual.getColor() + ") "
                );

                fila.add(atual.getLeft());
                fila.add(atual.getRight());

            } 
            else {
                System.out.print("null ");
            }
        }
    }

    public RBNode getRaiz() {
        return raiz;
    }
}