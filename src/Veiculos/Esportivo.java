package veiculos;


public class Esportivo extends Carro {
    public Esportivo(String nome) {
        super(nome);
    }

    @Override
    public void acelerar() {
        System.out.println(getNome() + " (Esporte) corta giro absurdamente!");
    }
}
