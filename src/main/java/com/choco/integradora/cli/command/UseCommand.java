package com.choco.integradora.cli.command;

import com.choco.integradora.cli.CommandContext;

public class UseCommand implements CliCommand {

    @Override
    public String name() {
        return "use";
    }

    @Override
    public void execute(String[] args, CommandContext context) {
        if (args.length != 2) {
            throw new IllegalArgumentException("Uso: use lote <id> | use nf <id> | use item <id>");
        }

        String type = args[0];
        Long id = Long.parseLong(args[1]);

        switch (type) {
            case "lote" -> context.getSelectionContext().useLote(id);
            case "nf" -> context.getSelectionContext().useNf(id);
            case "item" -> context.getSelectionContext().useItem(id);
            default -> throw new IllegalArgumentException("Tipo inválido: " + type);
        }

        System.out.println("Contexto atual: " + context.getSelectionContext().describe());
    }
}