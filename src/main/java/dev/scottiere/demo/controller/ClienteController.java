package dev.scottiere.demo.controller;

import dev.scottiere.demo.DTO.ClienteDTO;
import dev.scottiere.demo.Model.ClienteModel;
import dev.scottiere.demo.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {


    private ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("/boasVindas")
    public String boasVindas(){
        return "Boas Vindas";
    }


    @GetMapping("/listar")
    public List<ClienteModel> listarCliente(){
        return clienteService.listarClientes();
    }

    @GetMapping("/listar/{id}")
    public ClienteModel listarClientePorId(@PathVariable Long id){
       return clienteService.listarClientePorID(id);
    }


    @PostMapping("criar")
    public ClienteDTO criarCliente(@RequestBody ClienteDTO clienteDTO){
         return clienteService.criarCliente(clienteDTO);
    }

    @DeleteMapping("deletar/{id}")
    public void deletarClientePorId(@PathVariable Long id){
        clienteService.deletarCLientePorId(id);
    }


    @PutMapping("/alterar/{id}")
    public ClienteModel autaliazarClientePorId(@PathVariable Long id, @RequestBody ClienteModel clienteAtualizado){
           return clienteService.atualizarCliente(id,clienteAtualizado);
    }




}
