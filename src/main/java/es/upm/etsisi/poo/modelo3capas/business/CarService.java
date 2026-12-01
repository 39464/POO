package es.upm.etsisi.poo.modelo3capas.business;

public class CarService {
    private final ICarRepository repository;

    public CarService(ICarRepository carRepository) {
        this.repository = carRepository;
    }

    public void addCar(String plate, String model, String brand){
        //no se puede poner car, la terminal solo debe pasarle tipos primitivos
        Car car = this.repository.findCarByPlate(plate);
        if(car != null) throw new RuntimeException("Car already exists");
        Car newCar = new Car(plate, model, brand);
        this.repository.save(newCar);

    }
}
