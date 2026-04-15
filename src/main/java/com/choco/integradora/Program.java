package com.choco.integradora;

import com.choco.integradora.cli.CommandContext;
import com.choco.integradora.cli.CommandDispatcher;
import com.choco.integradora.infra.ConnectionSingleton;

import java.io.IOException;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        if (args.length > 0) {
            try (CommandContext context = new CommandContext()) {
                CommandDispatcher.dispatch(args, context);
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                ConnectionSingleton.closeFactory();
            }
            return;
        }

        try (
                Scanner scanner = new Scanner(System.in);
                CommandContext context = new CommandContext()
        ) {
            clear();
            System.out.println("Integradora CLI interativo. Digite help para ajuda.");
            while (true) {
                System.out.print("integradora> ");
                String line = scanner.nextLine();

                if (line == null || line.isBlank()) {
                    continue;
                }

                if ("exit".equalsIgnoreCase(line) || "quit".equalsIgnoreCase(line)) {
                    break;
                }

                if ("clear".equalsIgnoreCase(line)) {
                    clear();
                    continue;
                }

                String[] parts = line.trim().split("\\s+");
                CommandDispatcher.dispatch(parts, context);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionSingleton.closeFactory();
        }
    }

    public static void clear() {
        String os = System.getProperty("os.name");

        try {
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Error clearing the screen: " + e.getMessage());
        }
    }
}