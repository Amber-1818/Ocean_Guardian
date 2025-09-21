package com.faceauth;

import okhttp3.*;
import com.google.gson.*;

public class OceanDataFetcher {
    private static final String NASA_API_URL = "https://oceancolor.gsfc.nasa.gov/api/chlorophyll?lat=12&lon=72";

    public static String fetchChlorophyll() throws Exception {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder().url(NASA_API_URL).build();
        Response response = client.newCall(request).execute();
        if (response.isSuccessful()) {
            return response.body().string();
        }
        throw new Exception("Failed to fetch data: " + response.code());
    }

    public static void main(String[] args) throws Exception {
        String json = fetchChlorophyll();
        System.out.println("Chlorophyll Data: " + json);
    }
}

