package com.choco.integradora.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "nf")
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class NotaFiscal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo_movimentacao", nullable = false)
    private String tipoMovimentacao;

    @Column(name = "serie_documento", nullable = false)
    private String serieDocumento;

    @Column(name = "num_documento", nullable = false)
    private String numDocumento;

    @Column(name = "cod_cliente", nullable = false)
    private String codCliente;

    @Column(name = "data_emissao", nullable = false)
    private String dataEmissao;

    @Column(name = "cod_vendedor", nullable = false)
    private String codVendedor;

    @Column(name = "data_vencimento", nullable = false)
    private String dataVencimento;

    @Column(name = "cancelado", nullable = false)
    private Boolean cancelado;

    @Column(name = "perc_desconto_fin", nullable = false)
    private Double percDescontoFin;

    @Column(name = "perc_desconto_total", nullable = false)
    private Double percDescontoTotal;

    @Column(name = "valor_desconto_fin", nullable = false)
    private BigDecimal valorDescontoFin;

    @Column(name = "valor_desconto_total", nullable = false)
    private Short valorDescontoTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_lote", nullable = false)
    private Lote lote;

    @OneToMany(mappedBy = "notaFiscal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Item> itens = new ArrayList<>();
}
