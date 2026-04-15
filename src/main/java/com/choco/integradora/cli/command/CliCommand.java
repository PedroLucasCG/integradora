package com.choco.integradora.cli.command;

import com.choco.integradora.cli.CommandContext;

public interface CliCommand {
    String name();
    void execute(String[] args, CommandContext commandContext);
}
