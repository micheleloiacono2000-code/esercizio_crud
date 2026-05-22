package com.example.esercizio_crud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")

public class CarController {
    @Autowired
    private CarService carService;

    @PostMapping("/create/{modelName}/{type}")
    public CarEntity car(@PathVariable String modelName, @PathVariable String type) {
        CarEntity carEntity = new CarEntity(modelName, type);
        return carService.save(carEntity);
    }

    @GetMapping("/getCar/{id}")
    public CarEntity car(@PathVariable Long id) {
        CarEntity carEntity = carService.findByIdCar(id);
        return carEntity;
    }

    @GetMapping("/getAllCar")
    public List<CarEntity> listaAuto() {
        return carService.findAllCars();
    }

    @PutMapping("/update/{id}/{modelName}/{type}")
    public CarEntity updateCar(@PathVariable  Long id,@PathVariable String modelName , @PathVariable String type){
        CarEntity carEntity = carService.findByIdCar(id);
        if(carEntity.getModelName()== null || carEntity.getModelName().isBlank()){
            return  new CarEntity();
        }
        carEntity.setModelName(modelName);
        carEntity.setType(type);
        return carService.save(carEntity);
    }

    @DeleteMapping("/deleteOne/{id}")
    public ResponseEntity<String> deleteOne(@PathVariable Long id){
        CarEntity carEntity = carService.findByIdCar(id);
        if (carEntity.getModelName()== null ||  carEntity.getModelName().isBlank()){
            return ResponseEntity.status(404).body("non cancellato errore");
        }
        carService.deleteCar(id);
        return ResponseEntity.status(200).body("cancellato con successo");
    }

    @DeleteMapping("/deleteAll")
    public void deleteAll(){
        carService.deleteAllCar();
    }
}
