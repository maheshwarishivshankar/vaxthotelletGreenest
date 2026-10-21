import javax.swing.*;
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Plant> plants = new ArrayList<>();
        plants.add(new Palm("Laura", 5.0));
        plants.add(new Cactus("Igge", 0.2));
        plants.add(new CarnivorousPlant("Meatloaf", 0.7));
        plants.add(new Palm("Olof", 1.0));

       /* Map<String,Plant> plants = new HashMap<>();       //Använder jag HashMap
        plants.put("laura", new Palm("Laura",5.0));
        plants.put("igge",new Cactus("Igge", 0.2));
        plants.put("meatloaf",new CarnivorousPlant("Meatloaf", 0.7));
        plants.put("olof",new Palm("Olof", 1.0));*/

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
                        "No plant found named "+ input + " try again!");
                continue;
            }

           // Plant plantFound = plants.get(input.toLowerCase());//Använder jag HashMap

            double liquidAmount = plantFound.calculateAmount();  //Använder polymorphism
            LiquidType liquidType = plantFound.getLiquidType();
            JOptionPane.showMessageDialog(null, "You need to give "
                    +liquidType.getValue() + " " + plantFound.getName() + " "
                    + liquidAmount + " liter per day ");
            result = false;
        }
    }

    public static void printSeparator() {
        System.out.println("---------------------------------------------------");
    }

    public static String selectMenu() {


        while (true) {
            // visa menyn på dialog ruta.

            try {

                String input = JOptionPane.showInputDialog(null,
                        "                        \t\t* Växthotellet Greenest * " +
                                "\n___________________________________________________" +
                                "\n Greenest has the following plants :" +
                                "\n \t\tLaura" +
                                "\n \t\tIgge" +
                                "\n \t\tMeatloaf" +
                                "\n \t\tOlof" +
                                "\n___________________________________________________" +
                                "\n Which plant would you want to water?" +
                                "\n  Enter a plant name: ");

                // Step1 : Check null
                if (input == null) {
                    return null;
                    //break;
                }

                // Step2 : Check Entered Input/Option is NOT empty
                if (input.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Input cannot be empty! You have to enter plant name!");
                    continue;
                }
//                else{
//                    JOptionPane.showMessageDialog(null, "Plant not found");
//                }

                // Step 3: Check if input is symbol or number

                if (input.matches("[^\\p{L}]+")){
                    JOptionPane.showMessageDialog(null,
                            "You cannot enter Symbol or Number!");
                    continue;
                }

                // Step 4: Entered Input/Option is correct
//                if ((input.equalsIgnoreCase("Laura"))
//                        || (input.equalsIgnoreCase("Igge"))
//                        || (input.equalsIgnoreCase("Meatloaf"))
//                        || (input.equalsIgnoreCase("Olof")))
//                {
//                    return input;
//                }
//                else{
//                    JOptionPane.showMessageDialog(null, "Plant not found");
//                }
                return input;

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "An unexpected error occurred: " + e.getMessage());
                }
            }

        }

    }

