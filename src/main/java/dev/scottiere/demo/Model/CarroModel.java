package dev.scottiere.demo.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Table(name = "tb_carros")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CarroModel {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
     @Column(name = "modelo")
    private String modelo;
     @Enumerated(EnumType.STRING)
    private Marca marca;
    @Column(name = "anoFabricacao")
    private int anoFabricacao;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private ClienteModel cliente;


}
