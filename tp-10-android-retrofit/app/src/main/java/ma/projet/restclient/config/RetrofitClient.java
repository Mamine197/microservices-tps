package ma.projet.restclient.config;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

public class RetrofitClient {
    private static final String BASE_URL = "http://10.0.2.2:8082/";
    private static Retrofit retrofit;
    private static String currentFormat = "";

    public static Retrofit getClient(String converterType) {
        if (retrofit == null || !converterType.equals(currentFormat)) {
            currentFormat = converterType;
            Retrofit.Builder builder = new Retrofit.Builder().baseUrl(BASE_URL);
            if ("XML".equalsIgnoreCase(converterType)) {
                builder.addConverterFactory(SimpleXmlConverterFactory.createNonStrict());
            } else {
                builder.addConverterFactory(GsonConverterFactory.create());
            }
            retrofit = builder.build();
        }
        return retrofit;
    }
}
