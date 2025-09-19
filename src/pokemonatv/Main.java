package pokemonatv;

public class Main {
    public static void main(String[] args) {
        Treinador  marco= new Treinador(15,"marco");
        Treinador julia = new Treinador( 19,"julia");

        Pokemon pikachu = new Pokemon("Pikachu", "Elétrico", 5, 100);
        Pokemon squirtle = new Pokemon("Squirtle", "Água", 5, 100);

        marco.CapturarPokemons(pikachu);
        julia.CapturarPokemons(squirtle);


        Habilidade choqueDoTrovao = new Habilidade("Choque do Trovão", 20, "Elétrico");
        Habilidade jatoDeAgua = new Habilidade("Jato de Água", 18, "Água");

        pikachu.adicionarHabilidade(choqueDoTrovao);
        squirtle.adicionarHabilidade(jatoDeAgua);

        pikachu.receberDano(30);
        pikachu.evoluir();

        Batalha batalha = new Batalha(marco, julia);
        batalha.iniciar();


        batalha.registrarTurno(pikachu, squirtle); // Pikachu ataca Squirtle
        batalha.registrarTurno(squirtle, pikachu); // Squirtle ataca Pikachu

        marco.ListarPokemons();
        julia.ListarPokemons();
    }
}
