import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import weather.Period;
import weather.WeatherAPI;
import java.util.ArrayList;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
import com.fasterxml.jackson.databind.JsonNode;

public class OSM {
    public static ArrayList<Period> getCoords(String query) {
        String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://nominatim.openstreetmap.org/search?q="+encodedQuery+"&format=json")).build();
        HttpResponse<String> response = null;
        try {
            response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            e.printStackTrace();
        }

        ObjectMapper om = new ObjectMapper();
        JsonNode r = null;
        try {
            r = om.readTree(response.body());
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        if (r == null) {
            System.err.println("Failed to parse OSM JSon");
            return null;
        }

        double lat = Math.round(Double.parseDouble(r.get(0).get("lat").asText()) * 10000.0) / 10000.0;
        double lon = Math.round(Double.parseDouble(r.get(0).get("lon").asText()) * 10000.0) / 10000.0;
        return WeatherAPI.getGridPoints(lat, lon);
    }
}
