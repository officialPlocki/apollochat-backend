package org.apollochat;

import co.plocki.util.MongoDriver;
import com.sun.net.httpserver.HttpServer;
import org.apollochat.context.ContextRegistrar;
import org.apollochat.context.impl.ExampleContext;
import org.apollochat.context.impl.RootContext;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {

    private static MongoDriver mongoDriver;

    private static HttpServer httpServer;

    private static ContextRegistrar contextRegistrar;

    public static void main(String[] args) throws IOException {

        System.out.println("starting...");
        long time = System.currentTimeMillis();

        mongoDriver = new MongoDriver();

        httpServer = HttpServer.create(new InetSocketAddress(80), 0);
        contextRegistrar = new ContextRegistrar();



        //register context
        ExampleContext exampleContext = new ExampleContext();
        contextRegistrar.registerContext(exampleContext);
        httpServer.createContext(exampleContext.getContextPath(), exampleContext::responseAction);


        RootContext rootContext = new RootContext();
        contextRegistrar.registerContext(rootContext);
        httpServer.createContext(rootContext.getContextPath(), rootContext::responseAction);




        httpServer.setExecutor(null);

        httpServer.start();

        System.out.println("started ( " + (System.currentTimeMillis() - time) + "ms ).");



        Runtime.getRuntime().addShutdownHook(new Thread(() -> {

            httpServer.stop(0);
            mongoDriver.close();
            System.out.println("stopped.");

        }));
    }

    public static ContextRegistrar getContextRegistrar() {
        return contextRegistrar;
    }

    public static HttpServer getHttpServer() {
        return httpServer;
    }

    public static MongoDriver getMongoDriver() {
        return mongoDriver;
    }

}