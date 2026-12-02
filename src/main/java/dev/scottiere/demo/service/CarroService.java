package dev.scottiere.demo.service;

import dev.scottiere.demo.Model.CarroModel;
import dev.scottiere.demo.repository.CarroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarroService {

    private CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository) {
        this.carroRepository = carroRepository;
    }


    public List<CarroModel> listarCarro(){
        return carroRepository.findAll();
    }

    public CarroModel listarCarroPorId(Long id){
        Optional<CarroModel> carroPorId = carroRepository.findById(id);
        return carroPorId.orElse(null);
    }

    public CarroModel criarCarro(CarroModel carroModel){
        return carroRepository.save(carroModel);
    }

    public void deletarCarroPorId(Long id){
        carroRepository.deleteById(id);
    }


}
