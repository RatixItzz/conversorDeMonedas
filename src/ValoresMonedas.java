import com.google.gson.annotations.SerializedName;

import java.util.List;
import java.util.Map;

public record ValoresMonedas(
        String result,
        String base_code,
        @SerializedName("conversion_rates")
        Map<String, Double> conversionRates)



    {
        public String getBase_code() {
            return base_code;
        }


        public Map<String, Double> getConversionRates() {
            return conversionRates;
        }

        public Object getResult() {
            return result;
        }
    }
