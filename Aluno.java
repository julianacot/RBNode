public class Aluno implements Comparable<Aluno> {

    private String ra;
    private String nome;
    private double media;
    private int faltas;

    // Construtor
    public Aluno(String ra, String nome, double media, int faltas) {
        this.ra = ra;
        this.nome = nome;
        this.media = media;
        this.faltas = faltas;
    }

    // Getters
    public String getRA() {
        return ra;
    }

    public String getNome() {
        return nome;
    }

    public double getMedia() {
        return media;
    }

    public int getFaltas() {
        return faltas;
    }

    // Setters
    public void setRA(String ra) {
        this.ra = ra;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMedia(double media) {
        this.media = media;
    }

    public void setFaltas(int faltas) {
        this.faltas = faltas;
    }

    // compareTo: ordena pelo RA
    @Override
    public int compareTo(Aluno a) {
        return this.ra.compareTo(a.ra);
    }

    // toString
    @Override
    public String toString() {
        return "RA: " + ra +
               "\nNome: " + nome +
               "\nMédia: " + media +
               "\nFaltas: " + faltas;
    }
}