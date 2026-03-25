package com.choco.integradora.cli.command;

import com.choco.integradora.infra.ConnectionSingleton;
import com.choco.integradora.model.Item;
import com.choco.integradora.repository.ItemRepository;
import com.choco.integradora.service.ItemService;
import com.choco.integradora.service.MovimentoExportService;
import com.choco.integradora.service.MovimentoImportService;
import com.choco.integradora.service.NotaFiscalService;
import jakarta.persistence.EntityManager;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

public class CommandContext implements AutoCloseable {
    private final EntityManager em;

    @Getter
    private final ItemService itemService;
    @Getter
    private final NotaFiscalService notaFiscalService;
    @Getter
    private final MovimentoExportService movimentoExportService;
    @Getter
    private final MovimentoImportService movimentoImportService;

    CommandContext(EntityManager em) {
        this.em = ConnectionSingleton.getEntityManager();
        this.itemService = new ItemService();
        this.notaFiscalService = new NotaFiscalService();
        this.movimentoExportService = new MovimentoExportService();
        this.movimentoImportService = new MovimentoImportService();
    }

    @Override
    public void close() throws Exception {
        em.close();
    }
}
