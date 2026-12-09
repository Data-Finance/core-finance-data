package com.datafinance.bootstrap;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;

/**
 * Entry point dell'applicazione Quarkus.
 */
@QuarkusMain
public class CoreFinanceDataApplication {

    public static void main(String... args) {
        Quarkus.run(args);
    }
}
