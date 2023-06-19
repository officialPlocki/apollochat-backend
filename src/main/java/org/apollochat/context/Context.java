package org.apollochat.context;

import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.net.http.HttpResponse;

public abstract class Context {

    public abstract void responseAction(HttpExchange exchange) throws IOException;

    public abstract String getContextPath();

    public abstract String getContextName();

}
