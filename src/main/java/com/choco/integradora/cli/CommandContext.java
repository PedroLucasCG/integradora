package com.choco.integradora.cli;

import com.choco.integradora.infra.ConnectionSingleton;
import com.choco.integradora.service.ItemService;
import com.choco.integradora.service.MovimentoExportService;
import com.choco.integradora.service.MovimentoImportService;
import com.choco.integradora.service.NotaFiscalService;
import jakarta.persistence.EntityManager;
import lombok.Getter;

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
    @Getter
    private final SelectionContext selectionContext;

    public CommandContext() {
        this.em = ConnectionSingleton.getEntityManager();
        this.itemService = new ItemService();
        this.notaFiscalService = new NotaFiscalService();
        this.movimentoExportService = new MovimentoExportService();
        this.movimentoImportService = new MovimentoImportService();
        this.selectionContext = new SelectionContext();
    }

    @Override
    public void close() throws Exception {
        em.close();
    }
}
