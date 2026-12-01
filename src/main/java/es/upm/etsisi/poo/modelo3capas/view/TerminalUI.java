package es.upm.etsisi.poo.modelo3capas.view;

import es.upm.etsisi.poo.modelo3capas.business.CarService;

public class TerminalUI {
    private final CarService carService;

    public TerminalUI(CarService service) {
        this.carService = service;
    }

    //startpoint
    public void start(){
        System.out.println("Welcome");
        //menu

    }
}

