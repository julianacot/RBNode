public class RBNode {

    private Aluno info;
    private RBNode left;
    private RBNode right;
    private RBNode parent;
    private Color color; // RED ou BLACK

    // Construtor
    public RBNode(Aluno info) {
        this.info = info;
        this.left = null;
        this.right = null;
        this.parent = null;
        this.color = Color.RED; // todo novo nó entra vermelho
    }

    // Getters
    public Aluno getInfo() {
        return info;
    }

    public RBNode getLeft() {
        return left;
    }

    public RBNode getRight() {
        return right;
    }

    public RBNode getParent() {
        return parent;
    }

    public Color getColor() {
        return color;
    }

    // Setters
    public void setInfo(Aluno info) {
        this.info = info;
    }

    public void setLeft(RBNode left) {
        this.left = left;
    }

    public void setRight(RBNode right) {
        this.right = right;
    }

    public void setParent(RBNode parent) {
        this.parent = parent;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}