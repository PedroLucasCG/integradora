package com.choco.integradora.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cod_produto", nullable = false)
    private String codProduto;

    @Column(name = "qtd", nullable = false)
    private Long qtd;

    @Column(name = "valor", nullable = false)
    private BigDecimal valor;

    @Column(name = "valor_desconto", nullable = false)
    private BigDecimal valorDesconto;

    @Column(name = "valor_icms", nullable = false)
    private BigDecimal valorIcms;

    @Column(name = "aliquota_icms", nullable = false)
    private BigDecimal aliquotaIcms;

    @Column(name = "perc_reduc_base", nullable = false)
    private Double percReducBase;

    @Column(name = "valor_icms_st", nullable = false)
    private BigDecimal valorIcmsSt;

    @Column(name = "valor_ipi", nullable = false)
    private BigDecimal valorIpi;

    @Column(name = "perc_ipi", nullable = false)
    private Double percIpi;

    @Column(name = "cod_devolucao", nullable = false)
    private String codDevolucao;

    @Column(name = "cfop", nullable = false)
    private String cfop;

    @Column(name = "perc_desconto", nullable = false)
    private Double percDesconto;

    @Column(name = "cod_situacao_tribut", nullable = false)
    private String codSituacaoTribut;

    @Column(name = "cod_kit", nullable = false)
    private String codKit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nf", nullable = false)
    private NotaFiscal notaFiscal;
}
