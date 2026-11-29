package weather;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
import com.fasterxml.jackson.databind.JsonNode;


public class WeatherAPI {
    public static ArrayList<Period> getForecast(String fc) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(fc)).build();
        HttpResponse<String> response = null;
        try {
            response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        Root r = getObject(response.body());
        if(r == null){
            System.err.println("Failed to parse GridPoints JSon");
            return null;
        }
        return r.properties.periods;
    }

    public static ArrayList<Period> getGridPoints(double lat, double lon) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.weather.gov/points/"+lat+","+lon)).build();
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
            System.err.println("Failed to parse Points JSon");
            return null;
        }

        String fc = "";
        try {
            fc = r.get("properties").get("forecast").asText();
        } catch (NullPointerException e) {
            return null;
        }
        return getForecast(fc);
    }
    public static Root getObject(String json) {
        ObjectMapper om = new ObjectMapper();
        Root toRet = null;
        try {
            toRet = om.readValue(json, Root.class);
            ArrayList<Period> p = toRet.properties.periods;

        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return toRet;
    }
}
