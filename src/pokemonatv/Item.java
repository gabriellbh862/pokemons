package pokemonatv;

    public class Item {
        String nome;
        String efeito;
        public Item(String nome, String efeito) {
            this.nome = nome;
            this.efeito = efeito;
        }    public void aplicarCura(Pokemon pokemon1) {
            System.out.println("Cura aplicada +20 de vida");
            pokemon1.setVida(pokemon1.getVida() + 20);
        }
        public void aplicarEVO(Pokemon nome){
            System.out.println("O pokemon "+nome+"  evoluiu");
            nome.evoluir();
        }}
