package com.choco.integradora.cli.command;

import com.choco.integradora.cli.CommandContext;

public class ExportMovimentoCommand implements CliCommand{
    @Override
    public String name() {
        return "export-movimento";
    }

    @Override
    public void execute(String[] args, CommandContext commandContext) {

    }
}
