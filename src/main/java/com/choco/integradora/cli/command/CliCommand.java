package com.choco.integradora.cli.command;

public interface CliCommand {
    String name();
    void execute(String[] args, CommandContext commandContext);
}
