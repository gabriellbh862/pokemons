package pokemonatv;
import java.util.ArrayList;
public class Treinador {
    String nome;
    int idade;
    ArrayList<Pokemon> pokemons;

    public Treinador(int idade, String nome) {
        this.idade = idade;
        this.nome = nome;
        this.pokemons = new ArrayList<>();

    }
    public void ListarPokemons(){
        System.out.println("os pokemons de "+this.nome +" sao: ");
        for (Pokemon pokemon : pokemons) {
            System.out.println("- " + pokemon.getNome());
        }
    }
    public void CapturarPokemons(Pokemon novo) {
        pokemons.add(novo);
        System.out.println(this.nome+" pegou um novo pokemon,o nome dele é "+novo);

    }
    public String getNome() {
        return nome;
    }

}