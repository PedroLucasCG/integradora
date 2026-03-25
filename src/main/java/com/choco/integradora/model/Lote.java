package com.choco.integradora.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Lote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cod_distribuidor", nullable = false)
    private String codDistribuidor;

    @Column(name = "lote_timestamp", nullable = false)
    private LocalDateTime loteTimestamp;

    @Column(name = "tipo_movimentacao", nullable = false)
    private String tipoMovimentacao;

    @OneToMany(mappedBy = "lote", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NotaFiscal> notasFiscais = new ArrayList<>();
}
