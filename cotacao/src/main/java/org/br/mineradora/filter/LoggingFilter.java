package org.br.mineradora.filter;

import jakarta.ws.rs.client.ClientRequestContext;
import jakarta.ws.rs.client.ClientRequestFilter;
import jakarta.ws.rs.ext.Provider;
import java.io.IOException;

@Provider
public class LoggingFilter implements ClientRequestFilter {
    @Override
    public void filter(ClientRequestContext requestContext) throws IOException {
        System.out.println("Request URI: " + requestContext.getUri());
        System.out.println("Method: " + requestContext.getMethod());
        System.out.println("Headers: " + requestContext.getHeaders());
    }
}

