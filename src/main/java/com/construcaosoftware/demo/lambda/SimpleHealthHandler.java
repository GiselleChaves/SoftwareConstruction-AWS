package com.construcaosoftware.demo.lambda;

import com.amazonaws.serverless.proxy.model.AwsProxyResponse;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestStreamHandler;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;

/**
 * Simple health check handler that doesn't require Spring Boot initialization.
 * Used to verify API Gateway + Lambda integration is working.
 */
public class SimpleHealthHandler implements RequestStreamHandler {

    @Override
    public void handleRequest(InputStream inputStream, OutputStream outputStream, Context context) throws IOException {
        String response = "{" +
                "\"statusCode\": 200," +
                "\"body\": \"{\\\"status\\\":\\\"UP\\\", \\\"message\\\":\\\"Lambda is healthy\\\"}\","+
                "\"headers\": {\"Content-Type\": \"application/json\"}" +
                "}";

        outputStream.write(response.getBytes());
        outputStream.flush();
    }
}
