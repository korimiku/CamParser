package src.modules;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonReader;
import src.utils.WebUtils;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parse {

    public static List<ArrayList<String>> parseCountries() {

        HttpResponse<InputStream> countries = WebUtils.requestInputStream("http://www.insecam.org/en/jsoncountries/");

        Gson gson = new GsonBuilder().create();
        RootStructure json = gson.fromJson(new JsonReader(new InputStreamReader(countries.body())), RootStructure.class);

        ArrayList<String> codes = new ArrayList<>(json.getCountries().keySet());
        ArrayList<String> country = new ArrayList<>();
        ArrayList<String> count = new ArrayList<>();

        for(int i = 0; i < codes.size(); i++) {
            country.add(json.getCountries().get(codes.get(i)).getCountry());
            count.add(Integer.toString(json.getCountries().get(codes.get(i)).getCount()));
        }

        List<ArrayList<String>> result = new ArrayList<>();
        result.add(codes);
        result.add(country);
        result.add(count);


        return result;
    }


    public static List<String> parseRawCamIps(String code) {
        String countryUrl = "http://www.insecam.org/en/bycountry/" + code;
        String pagesRequest  = WebUtils.request(countryUrl).body();

        Pattern pagesPattern = Pattern.compile("\\(\"\\?page=\", [0-9]+, 1\\)");
        Matcher pagesMatcher = pagesPattern.matcher(pagesRequest);

        pagesMatcher.find();
        String pagesString = pagesMatcher.group();
        int pagesCount = Integer.parseInt(pagesString.substring(pagesString.indexOf(",") + 2, pagesString.lastIndexOf(",")));

        List<String> ipList = new ArrayList<>();
        Pattern countryPagePattern = Pattern.compile("https?://[0-9]+\\.[0-9]+\\.[0-9]+\\.[0-9]+:[0-9]+");

        while(pagesCount > 0) {
            String countryPageUrl = countryUrl + "/?page=" + pagesCount;
            String countryPageRequest = WebUtils.request(countryPageUrl).body();
            Matcher countryPageMatcher = countryPagePattern.matcher(countryPageRequest);

            countryPageMatcher.find();
            ipList.add(countryPageMatcher.group());
            pagesCount -= 1;
        }

        return ipList;
    }


}
//pagenavigator("?page=", 92, 1);x