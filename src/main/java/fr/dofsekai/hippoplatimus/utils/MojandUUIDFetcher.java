package fr.dofsekai.hippoplatimus.utils;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import java.util.UUID;

public class MojandUUIDFetcher {
    private static final String MOJANG_API = "https://api.mojang.com/users/profiles/minecraft/";

    public static UUID getUUIDFromName(String playerName) {
        try {
            URL url = new URL(MOJANG_API + playerName);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            if (connection.getResponseCode() != 200) {
                return null;
            }

            Scanner scanner = new Scanner(connection.getInputStream());
            StringBuilder json = new StringBuilder();
            while (scanner.hasNext()) {
                json.append(scanner.next());
            }
            scanner.close();

            String jsonString = json.toString();
            int idIndex = jsonString.indexOf("\"id\":\"") + 6;
            int idEnd = jsonString.indexOf("\"", idIndex);

            if (idEnd == -1) {
                return null;
            }

            String uuidStr = jsonString.substring(idIndex, idEnd);
            return formatUUID(uuidStr);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static UUID formatUUID(String uuidStr) {
        return UUID.fromString(uuidStr.replaceFirst(
                "(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})",
                "$1-$2-$3-$4-$5"
        ));
    }
}
