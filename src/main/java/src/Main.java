package src;

import src.modules.Parse;
import src.utils.CmdUtils;
import src.utils.FileUtils;

import java.io.File;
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

                    System.out.println("1)Search cam 2)Deep search cam");
                    String choise2 = scanner.nextLine();
                    List<String> camIps = new ArrayList<>();
                    if(choise2.equals("1")) {
                        System.out.println("\nParsing...");
                        camIps = Parse.parseCamIps(choice);
                    }else if(choise2.equals("2")) {
                        System.out.println("\nParsing...");
                        camIps = Parse.deepParseCamIps(choice);
                    }
                    System.out.println("Done.");
                    System.out.println("\n1)Print Ips 2)Write to File");
                    String choice3 = scanner.nextLine();
                        switch (choice3) {
                            case "1":
                                for(String camIp : camIps) {
                                    System.out.println();
                                    System.out.println(camIp);
                                }
                                break;
                            case "2":
                                File file = new File(choice + ".txt");
                                FileUtils.writeToFile(file, camIps);
                                System.out.println("\nSuccess");
                                break;
                        }
                }
                start = false;
            }else {
                start = false;
            }
        }
    }
}
