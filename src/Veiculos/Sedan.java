package veiculos;


public class Sedan extends Carro {
    public Sedan(String nome) {
        super(nome);
    }

    @Override
    public void acelerar() {
        System.out.println(getNome() + " (Sedan) acelera tranquilo...");
    }
}
