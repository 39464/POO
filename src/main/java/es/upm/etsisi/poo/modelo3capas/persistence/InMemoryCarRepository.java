package es.upm.etsisi.poo.modelo3capas.persistence;

import es.upm.etsisi.poo.modelo3capas.business.Car;
import es.upm.etsisi.poo.modelo3capas.business.ICarRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryCarRepository implements ICarRepository {
    //dar soporte a todos los métodos que el servicio necesite

    List<Car> cars;
    public InMemoryCarRepository() {
        cars = new ArrayList<>();
    }

    @Override
    public void save(Car car) {

    }

    @Override
    public void remove(String plate) {

    }

    @Override
    public Car findCarByPlate(String plate) {
        return null;
    }

    @Override
    public List<Car> findCarsByModel(String model) {
        return List.of();
    }
}
