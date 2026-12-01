package es.upm.etsisi.poo.modelo3capas;

import es.upm.etsisi.poo.modelo3capas.business.CarService;
import es.upm.etsisi.poo.modelo3capas.persistence.InMemoryCarRepository;
import es.upm.etsisi.poo.modelo3capas.view.TerminalUI;

public class App {

    //inyeccion de dependencias

    public static void main(String[] args) {
        InMemoryCarRepository inMemoryCarRepository = new InMemoryCarRepository();
        CarService carService = new CarService(inMemoryCarRepository);
        TerminalUI terminal = new TerminalUI(carService);
    }
}
