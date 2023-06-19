package org.apollochat.context.impl;

import co.plocki.json.BeautifulJson;
import com.sun.net.httpserver.HttpExchange;
import org.apollochat.context.Context;
import org.json.JSONObject;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;

public class ExampleContext extends Context {

    @Override
    public void responseAction(HttpExchange exchange) throws IOException {

        //example requests and implementations

        try {
            System.out.println("\n-- START OF REPORT --\n");

            //get query parameters
            String query = exchange.getRequestURI().getQuery();
            if(query != null) {
                String[] queryParts = query.split("&");
                String[] queryPart;
                for (String queryPart1 : queryParts) {
                    queryPart = queryPart1.split("=");
                    System.out.println(queryPart[0] + " = " + queryPart[1]);
                }

                HashMap<String, String> queryMap = new HashMap<>();
                for (String queryPart1 : queryParts) {
                    queryPart = queryPart1.split("=");
                    queryMap.put(queryPart[0], queryPart[1]);
                }
            }

            //get request method

            String method = exchange.getRequestMethod();
            System.out.println("Method: " + method);

            //get request protocol

            String protocol = exchange.getProtocol();
            System.out.println("Protocol: " + protocol);

            //get request URI

            String uri = exchange.getRequestURI().toString();
            System.out.println("URI: " + uri);

            //get request path

            String path = exchange.getRequestURI().getPath();
            System.out.println("Path: " + path);

            //get request query

            query = exchange.getRequestURI().getQuery();
            System.out.println("Query: " + query);

            //get request fragment

            String fragment = exchange.getRequestURI().getFragment();
            System.out.println("Fragment: " + fragment);

            //get request scheme

            String scheme = exchange.getRequestURI().getScheme();
            System.out.println("Scheme: " + scheme);

            //get request authority

            String authority = exchange.getRequestURI().getAuthority();
            System.out.println("Authority: " + authority);

            //get request host

            String host = exchange.getRequestURI().getHost();
            System.out.println("Host: " + host);

            //get request port

            int port = exchange.getRequestURI().getPort();
            System.out.println("Port: " + port);

            //get request path segments

            String[] pathSegments = exchange.getRequestURI().getPath().split("/");
            for (String pathSegment : pathSegments) {
                System.out.println("Path Segment: " + pathSegment);
            }

            //get request headers
            String header;
            for (String headerName : exchange.getRequestHeaders().keySet()) {
                header = exchange.getRequestHeaders().getFirst(headerName);
                System.out.println(headerName + " = " + header);
            }

            //get request cookies

            String cookie;
            for (String cookieName : exchange.getRequestHeaders().keySet()) {
                cookie = exchange.getRequestHeaders().getFirst(cookieName);
                System.out.println(cookieName + " = " + cookie);
            }

            //create cookie

            exchange.getResponseHeaders().add("Set-Cookie", "sessionkey=TOKEN");

            System.out.println("\n-- END OF REPORT --");
        } catch (Exception e) {
            e.printStackTrace();
        }

        //base64 response message

        String response = "Hello, World!";
        response = Base64.getEncoder().encodeToString(response.getBytes(StandardCharsets.UTF_8));

        //json response

        JSONObject json = new JSONObject();
        json.put("htmlResponseCode", 200);
        json.put("apiVersion", "v0.0.1-alpha");

        JSONObject data = new JSONObject();
        data.put("responseType", "text");
        data.put("encoding", "base64");
        data.put("response", response);

        json.put("data", data);
        json.put("returnMessage", "Example response");

        String responseJson = new BeautifulJson().beautiful(json.toString());
        responseJson = Base64.getEncoder().encodeToString(responseJson.getBytes(StandardCharsets.UTF_8));

        //get request body

        exchange.sendResponseHeaders(200, responseJson.getBytes(StandardCharsets.UTF_8).length);
        exchange.getResponseBody().write(responseJson.getBytes(StandardCharsets.UTF_8));
        exchange.getResponseBody().close();
        exchange.close();
    }

    @Override
    public String getContextPath() {
        return "/example";
    }

    @Override
    public String getContextName() {
        String ret = getContextPath().replaceFirst("/", "");
        if(ret.equals("")) {
            ret = "root";
        }
        return ret;
    }

}
