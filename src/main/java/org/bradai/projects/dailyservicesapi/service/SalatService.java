package org.bradai.projects.dailyservicesapi.service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.bradai.projects.dailyservicesapi.entity.SalatTimings;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class SalatService {

    private static final OkHttpClient client = new OkHttpClient();
    private static final Gson gson = new Gson();

    public SalatTimings getSalatTimings(String city, String country) throws IOException {

        SalatTimings timings = null;

        String url = String.format("https://api.aladhan.com/v1/timingsByCity?city=%s&country=%s&method=%d", city, country, 2);

        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }

            // 3. Read JSON string from body
            String jsonResponse = response.body().string();

            // 4. Parse with Gson
            JsonObject root = JsonParser.parseString(jsonResponse).getAsJsonObject();

            // Deserialize directly into Timings object
            timings = gson.fromJson(
                    root.getAsJsonObject("data").getAsJsonObject("timings"),
                    SalatTimings.class
            );

        }

        return timings;

    }

}
