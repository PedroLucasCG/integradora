package com.choco.integradora.cli.command;

import com.choco.integradora.cli.CommandContext;

public class HelpCommand implements CliCommand{
    @Override
    public String name() {
        return "help";
    }

    @Override
    public void execute(String[] args, CommandContext context) {
        System.out.println("""
                Comandos disponíveis:
                import-movimento <path>
                export-movimento <loteId> [outputDir]
                list-lotes
                list-nfs
                show-lote <loteId>
                show-nf <nfId>
                search-nf --numero <num>
                search-nf --cliente <cliente>
                search-item --produto <produto>
                update-item --nf <nfId> --produto <produto> --qtd <qtd>
                upsert-item --nf <nfId> --produto <produto> --qtd <qtd> --valor <valor>
                help
                """);
    }
}
