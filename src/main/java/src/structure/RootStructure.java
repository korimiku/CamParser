package src.structure;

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
