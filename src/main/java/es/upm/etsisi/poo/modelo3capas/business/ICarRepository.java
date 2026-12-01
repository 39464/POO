package es.upm.etsisi.poo.modelo3capas.business;

import java.util.List;

public interface ICarRepository {
    //tiene que ser transversal, no especificar el sistema de guardado
    //como está en la misma capa de Car, se puede referenciar

    void save (Car car);

    void remove(String plate);

    Car findCarByPlate(String plate);
    List<Car> findCarsByModel(String model);
}
