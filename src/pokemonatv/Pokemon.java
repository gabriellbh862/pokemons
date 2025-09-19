package pokemonatv;

import java.util.ArrayList;

public class Pokemon {
   String nome;
   String tipo;
   int nivel;
   int vida;
   ArrayList<Habilidade> habilidades;
    public Pokemon(String nome, String tipo, int nivel, int vida) {
       this.nome = nome;
       this.tipo = tipo;
       this.nivel = nivel;
       this.vida = vida;
       this.habilidades = new ArrayList<Habilidade>();
   }
   public void atacar(Pokemon oponente){
       System.out.println(this.nome + " atacou " + oponente.nome + "!");
   }
   public void receberDano(int dano){
       this.vida -= dano;
       System.out.println("O pokemon " + nome +" recebeu " +dano+" de dano");
   }
   public void evoluir(){
       this.nivel += 1;
       System.out.println("O pokemon " + nome + "evoluiu");
   }
    public void adicionarHabilidade(Habilidade habilidade) {
        habilidades.add(habilidade);
        System.out.println("aprendeu uma habilidade ");
    }
    public String getNome() {
        return nome;
    }
    public String getTipo() {
        return tipo;
    }
    public int getNivel() {
        return nivel;
    }
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
    public int getVida() {
        return vida;
    }
    public void setVida(int vida) {
        this.vida = vida;
    }
}

