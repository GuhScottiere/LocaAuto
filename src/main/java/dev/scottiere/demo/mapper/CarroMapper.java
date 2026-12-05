package dev.scottiere.demo.mapper;

import dev.scottiere.demo.DTO.CarroDTO;
import dev.scottiere.demo.Model.CarroModel;
import org.springframework.stereotype.Component;

@Component
public class CarroMapper {

    public CarroModel map(CarroDTO carroDTO){
        CarroModel carroModel = new CarroModel();
        carroModel.setId(carroDTO.getId());
        carroModel.setModelo(carroDTO.getModelo());
        carroModel.setMarca(carroDTO.getMarca());
        carroModel.setAnoFabricacao(carroDTO.getAnoFabricacao());
        carroModel.setCliente(carroDTO.getCliente());
        return carroModel;
    }

    public CarroDTO map(CarroModel carroModel){
        CarroDTO carroDTO = new CarroDTO();

        carroDTO.setId(carroModel.getId());
        carroDTO.setModelo(carroModel.getModelo());
        carroDTO.setMarca(carroModel.getMarca());
        carroDTO.setAnoFabricacao(carroModel.getAnoFabricacao());
        carroDTO.setCliente(carroModel.getCliente());
        return carroDTO;


    }
}
