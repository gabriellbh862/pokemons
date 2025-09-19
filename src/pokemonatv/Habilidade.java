package pokemonatv;

public class Habilidade {
    String nome;
    int poder;
    String tipo;

    public Habilidade(String nome, int poder, String tipo) {
        this.nome = nome;
        this.poder = poder;
        this.tipo = tipo;
        System.out.println("Habilidade criada");
    }
    public String getNome() {
        return nome;
    }
    public int getPoder() {
        return poder;
    }
    public void usarHabilidade(Habilidade habilidade, Pokemon alvo) {
        System.out.println(this.nome + " usou " + habilidade.getNome() + " em " + alvo.getNome() + "!");
        alvo.receberDano(habilidade.getPoder());
    }
}