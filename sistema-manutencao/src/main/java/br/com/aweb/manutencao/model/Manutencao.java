package br.com.aweb.manutencao.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
@ToString
public class Manutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do solicitante é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome do solicitante deve ter entre 3 e 100 caracteres.")
    @Column(length = 100, nullable = false)
    private String solicitante;

    @NotBlank(message = "O item é obrigatório.")
    @Size(min = 2, max = 100, message = "O item deve ter entre 2 e 100 caracteres.")
    @Column(length = 100, nullable = false)
    private String item;

    @NotBlank(message = "A descrição do problema é obrigatória.")
    @Size(min = 5, max = 255, message = "A descrição deve ter entre 5 e 255 caracteres.")
    @Column(length = 255, nullable = false)
    private String descricao;

    @Column(nullable = false)
    private LocalDateTime dataSolicitacao = LocalDateTime.now();

    @Column(nullable = true)
    private LocalDateTime dataEncerramento;

}