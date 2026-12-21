package src;

import src.modules.Parse;
import src.utils.CmdUtils;

import java.util.*;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        CmdUtils.printBanner();
        CmdUtils.printCountries();

        boolean start = true;
        Set<String> setCodes = new HashSet<>(Parse.parseCountries().get(0));
        while(start) {
            String choice = scanner.nextLine().toUpperCase();
            if(!choice.equals("EXIT")) {
                if(!setCodes.contains(choice)) {
                    System.out.println();
                    System.out.println("Type country code: ");
                } else {
                    // do something
                    System.out.println("Parsing...");
                    List<String> camIps = new ArrayList<>(Parse.parseRawCamIps(choice));
                    System.out.println("Done.");
                    System.out.println("Print ips?(yes/no)");
                    String choice2 = scanner.nextLine();
                    if(choice2.equals("yes")) {
                        for(String camIp : camIps) {
                            System.out.println();
                            System.out.println(camIp);
                        }
                    }
                    start = false;
                }
            }else {
                start = false;
            }
        }
    }
}
