public class AplicacaoRBTree {

    public static void main(String[] args) {

        RBTree arvore = new RBTree();

        // =========================
        // INSERÇÕES
        // =========================
        arvore.inserir(new Aluno("10", "Ana", 7.5, 2));
        arvore.inserir(new Aluno("05", "Bruno", 6.0, 1));
        arvore.inserir(new Aluno("20", "Carlos", 8.0, 0));
        arvore.inserir(new Aluno("03", "Diana", 9.0, 3));
        arvore.inserir(new Aluno("07", "Eduardo", 5.5, 4));

        // =========================
        // EM ORDEM
        // =========================
        System.out.println("=== EM ORDEM ===");
        arvore.emOrdem(arvore.getRaiz());

        // =========================
        // POR NÍVEL
        // =========================
        System.out.println("\n=== POR NÍVEL ===");
        arvore.porNivel();

        // =========================
        // BUSCA
        // =========================
        System.out.println("\n\n=== BUSCA ===");
        Aluno aluno = arvore.buscar("07");

        if (aluno != null) {
            System.out.println("Encontrado:");
            System.out.println(aluno);
        } else {
            System.out.println("Aluno não encontrado");
        }

        // =========================
        // ALTERAÇÃO
        // =========================
        System.out.println("\n=== ALTERAÇÃO ===");
        arvore.alterarAluno("07", 9.5, 0);

        System.out.println("Após alteração:");
        System.out.println(arvore.buscar("07"));
    }
}