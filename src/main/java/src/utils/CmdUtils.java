package src.utils;

import src.modules.Parse;

import java.util.*;

public class CmdUtils {


    public static void printBanner() {

        System.out.println(" _._     _,-'\"\"`-._\n" +
                "(,-.`._,'(       |\\`-/|\n" +
                "    `-.-' \\ )-`( , o o)\n" +
                "          `-    \\`_`\"'-");


    }

    public static void printCountries() {

        List<String> codes = new ArrayList<>(Parse.parseCountries().get(0));
        List<String> countries = new ArrayList<>(Parse.parseCountries().get(1));
        List<String> counts = new ArrayList<>(Parse.parseCountries().get(2));


        for(int i = 0; i < countries.size() ; i++) {
            System.out.println();
            System.out.println("Country: " + countries.get(i));
            System.out.println("Code: " + codes.get(i));
            System.out.println("Count: " + counts.get(i));
        }
        System.out.println();
        System.out.println("Type country code: ");
        System.out.println("Type exit to exit");


    }

}
