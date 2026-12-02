package dev.scottiere.demo.service;

import dev.scottiere.demo.Model.CarroModel;
import dev.scottiere.demo.Model.ClienteModel;
import dev.scottiere.demo.repository.CarroRepository;
import dev.scottiere.demo.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarroService {

    private CarroRepository carroRepository;
    private ClienteRepository clienteRepository;

    public CarroService(CarroRepository carroRepository,ClienteRepository clienteRepository) {
        this.carroRepository = carroRepository;
        this.clienteRepository = clienteRepository;
    }


    public List<CarroModel> listarCarro(){
        return carroRepository.findAll();
    }

    public CarroModel listarCarroPorId(Long id){
        Optional<CarroModel> carroPorId = carroRepository.findById(id);
        return carroPorId.orElse(null);
    }

    public CarroModel criarCarro(CarroModel carroModel){
        if (carroModel.getCliente() != null && carroModel.getCliente().getId() != null) {
            Long clienteId = carroModel.getCliente().getId();
            ClienteModel clienteBanco = clienteRepository.findById(clienteId).orElse(null);

            if (clienteBanco != null) {
                carroModel.setCliente(clienteBanco); // Associa o cliente gerenciado
            } else {
                throw new RuntimeException("Cliente com ID " + clienteId + " não encontrado!");
            }
        }

        return carroRepository.save(carroModel);
    }

    public void deletarCarroPorId(Long id){
        carroRepository.deleteById(id);
    }

    public CarroModel alterarCarroPorId(Long id, CarroModel carroAtualizado){
         if (carroRepository.existsById(id)){
             carroAtualizado.setId(id);
             return carroRepository.save(carroAtualizado);
         }
         return null;
    }

}
