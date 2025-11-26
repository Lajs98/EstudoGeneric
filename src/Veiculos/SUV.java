package veiculos;


public class SUV extends Carro {
    public SUV(String nome) {
        super(nome);
    }

    @Override
    public void acelerar() {
        System.out.println(getNome() + " (SUV) muita potencia na aceleração...");
    }
}
