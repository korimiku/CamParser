package src.modules;

import java.util.LinkedHashMap;
import java.util.Map;

public class RootStructure {

    private Map<String, Countries> countries = new LinkedHashMap<>();

    public Map<String, Countries> getCountries() {
        return countries;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

class Countries {

    private String country;
    private int count;

    public int getCount() {
        return count;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return "country: " + this.country + ", count: " + this.count;
    }
}