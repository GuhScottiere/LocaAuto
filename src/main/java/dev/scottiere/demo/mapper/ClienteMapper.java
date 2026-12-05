package dev.scottiere.demo.mapper;

import dev.scottiere.demo.DTO.CarroDTO;
import dev.scottiere.demo.DTO.ClienteDTO;
import dev.scottiere.demo.Model.CarroModel;
import dev.scottiere.demo.Model.ClienteModel;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteModel map(ClienteDTO clienteDTO){
        ClienteModel clienteModel = new ClienteModel();
        clienteModel.setId(clienteDTO.getId());
        clienteModel.setNome(clienteDTO.getNome());
        clienteModel.setIdade(clienteDTO.getIdade());
        clienteModel.setEmail(clienteDTO.getEmail());
        clienteModel.setCarro(clienteDTO.getCarro());
         return clienteModel;
    }

     public ClienteDTO map(ClienteModel clienteModel){
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setId(clienteModel.getId());
        clienteDTO.setNome(clienteModel.getNome());
        clienteDTO.setIdade(clienteModel.getIdade());
        clienteDTO.setEmail(clienteModel.getEmail());
        clienteDTO.setCarro(clienteModel.getCarro());
        return clienteDTO;
     }
}
