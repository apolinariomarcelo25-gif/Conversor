package conversor.api;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Map;
import java.util.HashMap;

public class CurrencyService {

    private static final String API_KEY = "a3bba357bb2c8142004f0989";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static Map<String, Double> getRates(String baseCurrency) throws Exception {

        String json = ApiClient.get(BASE_URL + baseCurrency);

        JsonElement element = JsonParser.parseString(json);
        JsonObject root = element.getAsJsonObject();

        JsonObject conversionRates = root.getAsJsonObject("conversion_rates");

        String[] currencies = {"ARS", "BOB", "BRL", "CLP", "COP", "USD"};

        Map<String, Double> rates = new HashMap<>();

        for (String c : currencies) {
            rates.put(c, conversionRates.get(c).getAsDouble());
        }

        return rates;
    }
}