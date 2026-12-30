package com.example.car.web;

import com.example.car.entities.Car;
import com.example.car.repositories.CarRepository;
import com.example.car.services.ClientApi;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {
    private final CarRepository carRepository;
    private final ClientApi clientApi;

    public CarController(CarRepository carRepository, ClientApi clientApi) {
        this.carRepository = carRepository;
        this.clientApi = clientApi;
    }

    @PostMapping
    public Car save(@RequestBody Car car) {
        return carRepository.save(car);
    }

    @GetMapping
    public List<Car> findAll() {
        List<Car> cars = carRepository.findAll();
        cars.forEach(c -> c.setClient(clientApi.findClientById(c.getClientId())));
        return cars;
    }

    @GetMapping("/byClient/{clientId}")
    public List<Car> findByClient(@PathVariable Long clientId) {
        return carRepository.findByClientId(clientId);
    }
}
