package com.choco.integradora;

import com.choco.integradora.cli.CommandDispatcher;
import jakarta.persistence.EntityManager;

import static com.choco.integradora.infra.ConnectionSingleton.getEntityManager;

public class Program {

    public static void main(String[] args) {
        CommandDispatcher.dispatch(args);
    }
}
