package org.konstantinafonin.hackthebank.year2024.common;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Map;

public class HttpCalls {

    public static String callEndpoint(String urlString, String method, Map<String, String> parameters) throws Exception {
        return callEndpoint(urlString, method, parameters, Collections.emptyMap());
    }

    public static String callEndpoint(String urlString, String method, Map<String, String> parameters, Map<String, String> headers) throws Exception {

        String paramsString = encodeParameters(parameters);

        if (method.equals("GET")) {
            urlString = urlString + "?" + paramsString;
        }

        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod(method);
        for (Map.Entry<String, String> header : headers.entrySet()) {
            connection.setRequestProperty(header.getKey(), header.getValue());
        }


        connection.setDoInput(true);

        if (method.equals("POST")) {
            connection.setDoOutput(true);
            OutputStream outputStream = connection.getOutputStream();
            outputStream.write(paramsString.getBytes(StandardCharsets.UTF_8));
            outputStream.flush();
            outputStream.close();
        }

        int responseCode = connection.getResponseCode();

        System.out.println("responseCode = " + responseCode);

        InputStream inputStream = connection.getInputStream();

        return new String(inputStream.readAllBytes());
    }

    private static String encodeParameters(Map<String, String> parameters) {

        StringBuilder result = new StringBuilder();

        for (Map.Entry<String, String> parameter : parameters.entrySet()) {

            if (result.length() != 0) {
                result.append("&");
            }

            result.append(parameter.getKey()).append("=").append(URLEncoder.encode(parameter.getValue(), StandardCharsets.UTF_8));
        }

        return result.toString();
    }

}
