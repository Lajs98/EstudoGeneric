package app;

import veiculos.Carro;
import veiculos.Sedan;
import veiculos.SUV;
import veiculos.Esportivo;

import java.util.ArrayList;
import java.util.List;


public class App {

    public static void main(String[] args) {
       
        List<Carro> listaDeCarros = new ArrayList<>();

        
        listaDeCarros.add(new Sedan("Honda Civic"));
        listaDeCarros.add(new SUV("Toyota Hilux"));
        listaDeCarros.add(new Esportivo("Ferrari Italia"));

        
        imprimir(listaDeCarros);
    }

    
    public static <T extends Carro> void imprimir(List<T> lista) {
        for (T carro : lista) {
            System.out.println("Carro: " + carro.getNome());
            carro.acelerar(); 
        }
    }
}
