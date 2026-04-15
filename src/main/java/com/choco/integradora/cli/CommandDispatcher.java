package com.choco.integradora.cli;

import com.choco.integradora.cli.command.*;

import java.util.HashMap;
import java.util.Map;

public class CommandDispatcher {
    private static final Map<String, CliCommand> COMMANDS = new HashMap<>();

    static {
        register(new HelpCommand());
        register(new ImportMovimentoCommand());
        register(new ExportMovimentoCommand());
        register(new ListLotesCommand());
    }

    private static void register(CliCommand command) {
        COMMANDS.put(command.name(), command);
    }

    public static void dispatch(String[] args, CommandContext context) {
        if (args.length == 0) {
            COMMANDS.get("help").execute(new String[0], null);
            return;
        }

        CliCommand command = COMMANDS.get(args[0]);

        if (command == null) {
            System.out.println("Comando não reconhecido: " + args[0]);
            COMMANDS.get("help").execute(new String[0], null);
            return;
        }

        String[] commandArgs = new String[args.length - 1];
        System.arraycopy(args, 1, commandArgs, 0, commandArgs.length);

        try {
            command.execute(commandArgs, context);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}