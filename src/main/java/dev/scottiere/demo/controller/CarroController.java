package dev.scottiere.demo.controller;

import dev.scottiere.demo.Model.CarroModel;
import dev.scottiere.demo.mapper.CarroMapper;
import dev.scottiere.demo.service.CarroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carros")
public class CarroController {

    private CarroService carroService;
    private final CarroMapper carroMapper;

    public CarroController(CarroService carroService, CarroMapper carroMapper) {
        this.carroService = carroService;
        this.carroMapper = carroMapper;
    }

    @GetMapping("/listar")
    public List<CarroModel> listarCarros() {
        return carroService.listarCarro();
    }


    @GetMapping("/listar/{id}")
    public CarroModel listarCarroPorId(@PathVariable Long id) {
        return carroService.listarCarroPorId(id);
    }

    @PostMapping("/criar")
    public CarroModel criarCarro(@RequestBody CarroModel carroModel) {
        return carroService.criarCarro(carroModel);
    }

    @DeleteMapping("/deletar")
    public void deletarClientePorId(@PathVariable Long id) {
        carroService.deletarCarroPorId(id);
    }

    @PutMapping("/alterar/{id}")
    public CarroModel alterarCarroPorId(@PathVariable Long id, @RequestBody CarroModel carroAtualizado) {
        return carroService.alterarCarroPorId(id, carroAtualizado);

    }
}
