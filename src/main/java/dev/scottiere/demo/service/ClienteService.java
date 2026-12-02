package dev.scottiere.demo.service;

import dev.scottiere.demo.Model.ClienteModel;
import dev.scottiere.demo.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClienteModel> listarClientes(){
        return clienteRepository.findAll();

    }

    public ClienteModel listarClientePorID(Long id){
        Optional<ClienteModel> clientePorId = clienteRepository.findById(id);
        return clientePorId.orElse(null);
    }


    public ClienteModel criarCliente(ClienteModel clienteModel){
        return  clienteRepository.save(clienteModel);
    }

    public void deletarCLientePorId(Long id){
        clienteRepository.deleteById(id);
    }

    public ClienteModel atualizarCliente(Long id, ClienteModel clienteAtualizado){
        if(clienteRepository.existsById(id)){
            clienteAtualizado.setId(id);
            return clienteRepository.save(clienteAtualizado);
        }
        return null;
    }


}
