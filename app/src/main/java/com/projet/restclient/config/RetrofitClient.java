package com.projet.restclient.config;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

public class RetrofitClient {
    private static Retrofit instanceRetrofit = null;
    private static String formatCourant = null;
    private static final String URL_BASE = "http://10.0.2.2:8082/";

    public static Retrofit getClient(String typeFormat) {
        if (instanceRetrofit == null || !typeFormat.equals(formatCourant)) {
            formatCourant = typeFormat;
            Retrofit.Builder builder = new Retrofit.Builder()
                    .baseUrl(URL_BASE);

            if ("JSON".equals(typeFormat)) {
                builder.addConverterFactory(GsonConverterFactory.create());
            } else if ("XML".equals(typeFormat)) {
                builder.addConverterFactory(SimpleXmlConverterFactory.createNonStrict());
            }

            instanceRetrofit = builder.build();
        }
        return instanceRetrofit;
    }
}