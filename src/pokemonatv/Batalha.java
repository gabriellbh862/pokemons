package pokemonatv;

public class Batalha {
    Treinador treinador1;
    Treinador treinador2;
    public Batalha() {    }
    public Batalha(Treinador treinador1, Treinador treinador2) {
        this.treinador1 = treinador1;
        this.treinador2 = treinador2;
    }
    public void iniciar(){
        System.out.println("A batalha comecou");
    }
    public void registrarTurno(Pokemon pokemon1, Pokemon pokemon2) {
        System.out.println("Turno de batalha: " + pokemon1.getNome() + " (de " + treinador1.getNome() + ") VS " + pokemon2.getNome() + " (de " + treinador2.getNome() + ")");
    }}