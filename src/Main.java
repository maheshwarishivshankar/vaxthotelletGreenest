import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.List;

public class Main {

    //  Konstanter for inga hårdkodade strängar eller siffror i koden
    private static final String HOTEL_TITLE = "Växthotellet Greenest";
    private static final String ERROR_TITLE = "Invalid Input";

    private static final String MAIN_MENU = "                        \t\t* Växthotellet Greenest * " +
            "\n___________________________________________________" +
            "\n Greenest has the following plants :" +
            "\n \t\tLaura" +
            "\n \t\tIgge" +
            "\n \t\tMeatloaf" +
            "\n \t\tOlof" +
            "\n___________________________________________________" +
            "\n Which plant would you want to water?" +
            "\n  Enter a plant name: ";

    private static final String LAURA_NAME = "Laura";
    private static final double LAURA_HEIGHT = 5.0;

    private static final String IGGE_NAME = "Igge";
    private static final double IGGE_HEIGHT = 0.20;

    private static final String MEATLOAF_NAME = "Meatloaf";
    private static final double MEATLOAF_HEIGHT = 0.7;

    private static final String OLOF_NAME = "Olof";
    private static final double OLOF_HEIGHT = 1.0;

    public static void main(String[] args) {


        List<Plant> plants = new ArrayList<>();
        plants.add(new Palm(LAURA_NAME, LAURA_HEIGHT));
        plants.add(new Cactus(IGGE_NAME, IGGE_HEIGHT));
        plants.add(new CarnivorousPlant(MEATLOAF_NAME, MEATLOAF_HEIGHT));
        plants.add(new Palm(OLOF_NAME, OLOF_HEIGHT));

       /* Map<String,Plant> plants = new HashMap<>();//Använder jag HashMap
        plants.put(LAURA_NAME.toLowerCase(), new Palm(LAURA_NAME, LAURA_HEIGHT));
        plants.put(IGGE_NAME.toLowerCase(),new Cactus(IGGE_NAME, IGGE_HEIGHT));
        plants.put(MEATLOAF_NAME.toLowerCase(),new CarnivorousPlant(MEATLOAF_NAME, MEATLOAF_HEIGHT));
        plants.put(OLOF_NAME.toLowerCase(),new Palm(OLOF_NAME, OLOF_HEIGHT));*/

        boolean result = true;

        while (result) {

            String input = selectMenu();

            // User Click Cancel button
            if (input == null) {
                break;
            }

            Plant plantFound = null;

            for (Plant plant : plants) {        //Använder Inkapsling Plant.getName (Private variable)
                if (plant.getName().equalsIgnoreCase(input)) {
                    plantFound = plant;
                    break;
                }
            }

            if (plantFound == null ) {
                JOptionPane.showMessageDialog(null,
                        "No plant found named "+ input + " try again!",
                        ERROR_TITLE, JOptionPane.WARNING_MESSAGE);
                continue;
            }

            // Plant plantFound = plants.get(input.toLowerCase());       //Använder jag HashMap

            double liquidAmount = plantFound.calculateAmount();  //Använder polymorphism
            LiquidType liquidType = plantFound.getLiquidType();     // Använder enum getLiquidType
            JOptionPane.showMessageDialog(null, "You need to give "
                            +liquidType.getValue() + " " + plantFound.getName() + " "
                            + String.format("%.2f",liquidAmount) + " liter per day ",HOTEL_TITLE,
                    JOptionPane.INFORMATION_MESSAGE);
            result = false;
        }
    }


    public static void printSeparator() {

        JOptionPane.showMessageDialog(null,"---------------------------------------------------");
    }


    public static String selectMenu() {


        while (true) {

            // visa menyn på dialog ruta.
            try {

                String input = JOptionPane.showInputDialog(
                        null,
                        MAIN_MENU,
                        HOTEL_TITLE,
                        JOptionPane.QUESTION_MESSAGE
                );


                // Step1 : Check null User Click Cancel button
                if (input == null) {
                    return null;
                }

                // Step2 : Check Entered Input/Option is NOT empty
                if (input.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Input cannot be empty! You have to enter plant name!" ,
                            ERROR_TITLE, JOptionPane.ERROR_MESSAGE);
                    continue;
                }

                // Step 3: Check if input is symbol or number
                if (!input.matches("[\\p{L} \\-]+")){
                    JOptionPane.showMessageDialog(null,
                            "You cannot enter Symbol or Number!",
                            ERROR_TITLE, JOptionPane.WARNING_MESSAGE);
                    continue;
                }

                return input;

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "An unexpected error occurred: " + e.getMessage(),
                        ERROR_TITLE, JOptionPane.ERROR_MESSAGE);
            }
        }

    }

}

