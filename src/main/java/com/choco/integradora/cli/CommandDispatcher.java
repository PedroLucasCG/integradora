package com.choco.integradora.cli;

//import-movimento <path>
//export-movimento <loteId> [outputDir]
//list-lotes
//list-nfs
//show-lote <loteId>
//show-nf <nfId>
//search-nf --numero <num>
//search-nf --cliente <codCliente>
//search-item --produto <codProduto>
//update-item --nf <nfId> --produto <codProduto> --qtd <qtd>
//upsert-item --nf <nfId> --produto <codProduto> --qtd <qtd> --valor <valor>
//help
public class CommandDispatcher {
    public static void dispatch(String[] args) {
        if (args.length == 0) {
            return;
        }

        switch (args[0]) {
            case "import-movimento":
                System.out.println("Importando movimento...");
                break;
            case "export-movimento":
                System.out.println("Exportando movimento...");
                break;
            case "list-lotes":
                System.out.println("Listando lotes...");
                break;
            case "list-nfs":
                System.out.println("Listando nfs...");
                break;
            case "show-lote":
                System.out.println("Listando lote...");
                break;
            case "show-nf":
                System.out.println("Listando nf...");
                break;
            case "search-nf":
                System.out.println("Procurando nf...");
                break;
            case "search-item":
                System.out.println("Procurando item...");
                break;
            case "update-item":
                System.out.println("Atualizando item...");
                break;
            case "upsert-item":
                System.out.println("Atualizando ou inserindo item...");
                break;
            case "help":
                printHelp();
                break;
            default:
                System.out.println(
                        "O argumento "
                        +  args[0]
                        + " não é reconhecido. Use help para ver os comandos disponíveis."
                );
                break;
        }
    }

    private static void printHelp() {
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
