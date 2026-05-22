package com.example.esercizio_crud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {
    @Autowired
    private CarRepository carRepository;

    public boolean existById(Long id){
        return carRepository.existsById(id);
    }
    public CarEntity save(CarEntity carEntity){
        return carRepository.save(carEntity);
    }

    public CarEntity findByIdCar(Long id){
        if(existById(id)){
            CarEntity carEntity = carRepository.findById(id).get();
            return carEntity;
        }
        return new CarEntity();
    }

    public List<CarEntity> findAllCars(){
        return carRepository.findAll();
    }

    public void deleteCar(Long id){
        findByIdCar(id);
        carRepository.deleteById(id);
    }
    public void deleteAllCar(){
        carRepository.deleteAll();
    }

}

