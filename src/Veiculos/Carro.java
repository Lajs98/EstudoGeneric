package veiculos;


public abstract class Carro extends Veiculo {
    public Carro(String nome) {
        super(nome);
    }

    // Contrato que obriga cada tipo de carro a declarar como acelera
    public abstract void acelerar();
}
