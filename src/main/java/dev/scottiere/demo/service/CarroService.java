package dev.scottiere.demo.service;

import dev.scottiere.demo.Model.CarroModel;
import dev.scottiere.demo.repository.CarroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {

    private CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository) {
        this.carroRepository = carroRepository;
    }


    public List<CarroModel> listarCarro(){
        return carroRepository.findAll();
    }

}
