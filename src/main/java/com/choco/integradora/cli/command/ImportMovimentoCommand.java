package com.choco.integradora.cli.command;

import com.choco.integradora.cli.CommandContext;

public class ImportMovimentoCommand implements CliCommand{
    @Override
    public String name() {
        return "import-movimento";
    }

    @Override
    public void execute(String[] args, CommandContext commandContext) {
        if (args.length != 1) {
            throw new IllegalArgumentException("Uso: import-movimento <path>");
        }

        Long loteId = commandContext.getMovimentoImportService().importar(args[0]);
        System.out.println("Lote importado com sucesso! Lote ID: " + loteId);
    }
}
