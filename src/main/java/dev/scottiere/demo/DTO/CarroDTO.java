package dev.scottiere.demo.DTO;

import dev.scottiere.demo.Model.ClienteModel;
import dev.scottiere.demo.Model.Marca;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarroDTO {
        private Long id;
        private String modelo;
        private Marca marca;
        private int anoFabricacao;
        private ClienteModel cliente;

    }
