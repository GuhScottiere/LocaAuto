package dev.scottiere.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tb_clientes")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ClienteModel {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
     @Column(name = "nome")
    private String nome;
     @Column(name ="idade")
    private int idade;
    @Column(unique = true)
    private String email;
    @OneToMany(mappedBy = "cliente")
    @JsonIgnore
    private List<CarroModel> carro;


}
