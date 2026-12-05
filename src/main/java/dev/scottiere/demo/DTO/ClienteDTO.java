package dev.scottiere.demo.DTO;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.scottiere.demo.Model.CarroModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class ClienteDTO {


    private Long id;
    private String nome;
    private int idade;
    private String email;
    private List<CarroModel> carro;

}
