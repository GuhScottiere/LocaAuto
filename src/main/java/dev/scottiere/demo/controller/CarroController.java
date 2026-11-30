package dev.scottiere.demo.controller;

import dev.scottiere.demo.Model.CarroModel;
import dev.scottiere.demo.service.CarroService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/carros")
public class CarroController {

    private CarroService carroService;

    public CarroController(CarroService carroService) {
        this.carroService = carroService;
    }





    @GetMapping("/listar")
    public List<CarroModel> listarCarros(){
        return carroService.listarCarro();
    }
}
