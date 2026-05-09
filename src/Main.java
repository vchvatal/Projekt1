import com.engeto.houseplants.ListOfPlants;
import com.engeto.houseplants.Plant;
import com.engeto.houseplants.Settings;
import com.engeto.houseplants.exception.PlantException;

import java.time.LocalDate;
import java.util.Comparator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    /**
     * Hlavní metoda, start programu
     */
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        try {
            // Vytvoření rostlin
            Plant plant1 = new Plant(
                    "Fíkus");
            Plant plant2 = new Plant(
                    "Eukalyptus",
                    14);
            Plant plant3 = new Plant(
                    "Kopretina",
                    "Zakoupeno v zahradnictví",
                    LocalDate.of(2026,3,15), // Planted
                    LocalDate.of(2026,3,22), // Watering
                    7);
            Plant plant4 = new Plant(
                    "Kaktus",
                    "",
                    LocalDate.of(2026,3,15), // Planted
                    LocalDate.of(2026,3,22), // Watering
                    7);
            Plant plant5 = new Plant(
                    "Petrklíč",
                    "Dar",
                    LocalDate.of(2026,3,15), // Planted
                    LocalDate.of(2026,3,22), // Watering
                    7);

            // Test výjímek třídy Plants
            // plant2.setFrequencyOfWatering(0);
            // plant3.setWatering(LocalDate.of(2026,3,14));

            // Výpis data zálivky rostliny plant1
            System.out.println("Výpis data zálivky rostliny plant1");
            System.out.println(plant1.getWateringInfo());
            System.out.println();

            // Nastavení dnešního data zálivky pro rostlinu plant3 + výpis dané rostliny
            System.out.println("Nastavení dnešního data zálivky pro rostlinu plant3 + výpis dané rostliny");
            plant3.doWateringNow();
            System.out.println(plant3.getWateringInfo());
            System.out.println();

            // Naplnění seznamů rostlin
            ListOfPlants listOfPlants1 = new ListOfPlants();
            listOfPlants1.addPlant(plant1);
            listOfPlants1.addPlant(plant2);
            listOfPlants1.addPlant(plant3);
            listOfPlants1.addPlant(plant4);
            listOfPlants1.addPlant(plant5);

            ListOfPlants listOfPlants2 = new ListOfPlants(listOfPlants1);

            // Výpis původních seznamů rostlin
            listOfPlants1.printPlants("Seznam rostlin č. 1 - původní:");
            System.out.println();
            listOfPlants2.printPlants("Seznam rostlin č. 2 - původní:");
            System.out.println();

            // Přidání rostliny
            listOfPlants2.addPlant(new Plant("Pampeliška"));

            // Odebrání rostliny
            listOfPlants2.removePlant(plant2);

            // Výpis upraveného seznamu rostlin 2
            listOfPlants2.printPlants("Seznam rostlin č. 2 - upravený:");
            System.out.println();

            // Získání rostliny na indexu 1 ze Seznam rostlin č. 2 - upravený:
            System.out.println("Získání rostliny na indexu 1 ze Seznam rostlin č. 2 - upravený");
            Plant plant = listOfPlants2.getPlant(1);
            System.out.println("Rostlina na indexu 1: " + plant.getName());
            System.out.println();

            // Vytvoření kopie seznamu rostlin č. 1 (pomocí konstruktoru)
            System.out.println("Vytvoření kopie seznamu rostlin č. 1 (pomocí konstruktoru)");
            ListOfPlants listOfPlants1Copy = new ListOfPlants(listOfPlants1);
            listOfPlants1Copy.printPlants("Seznam rostlin č. 1 - upravený, kopie pomocí konstruktoru:");
            System.out.println();

            // Vytvoření kopie seznamu rostlin č. 2 (pomocí metody)
            System.out.println("Vytvoření kopie seznamu rostlin č. 2 (pomocí metody)");
            ListOfPlants listOfPlants2Copy = listOfPlants2.getCopyOfPlants();
            listOfPlants2Copy.printPlants("Seznam rostlin č. 2 - upravený, kopie pomocí metody:");
            System.out.println();

            // Výpis seznamu rostlin č. 1 - rostliny k zálivce
            listOfPlants1.getPlantsBeWatered().printPlants ("Seznam rostlin č. 1 - rostliny k zálivce:");
            System.out.println();

            // Výpis seřazeného seznamu rostlin č. 1 podle jména
            listOfPlants1.sortPlants();
            listOfPlants1.printPlants("Seznam rostlin č. 1 - seřazený podle jména:");
            System.out.println();

            // Výpis seřazeného seznamu rostlin č. 1 podle data zálivky a jména
            listOfPlants1.sortPlants(Comparator.comparing(Plant::getWatering).thenComparing(Plant::getName));
            listOfPlants1.printPlants("Seznam rostlin č. 1 - seřazený podle data zálivky a jména:");
            System.out.println();

            // Kontrolní výpis obsahu souboru "kvetiny.txt"
            ListOfPlants listOfPlantsFromFile = new ListOfPlants();
            try {
                listOfPlantsFromFile.printContentFromFile(Settings.getInputFilenamePlants());
            } catch (PlantException e) {
                System.err.println("Chyba při načítání souboru: " + e.getMessage());
            }
            System.out.println();

            // Načtení seznamu rostlin ze souboru "kvetiny.txt" + výpis načteného souboru
            listOfPlantsFromFile.clearPlants();
            try {
                listOfPlantsFromFile.loadPlantsFromFile(Settings.getInputFilenamePlants(), Settings.getDelimiter());
            } catch (PlantException e) {
                System.err.println("Chyba při načítání souboru: " + e.getMessage());
            }

            listOfPlantsFromFile.printPlants("Seznam rostlin ze souboru: " + Settings.getInputFilenamePlants());
            System.out.println();

            // Úprava seznamu a uložení do souboru "kvetiny.txt"
            listOfPlantsFromFile.getPlant(1).setNotes("Pečlivě zalévat");
            listOfPlantsFromFile.savePlantsToFile(Settings.getInputFilenamePlants(), Settings.getDelimiter());

            // Načtení seznamu rostlin z upraveného souboru "kvetiny.txt" + výpis načteného souboru
            listOfPlantsFromFile.clearPlants();
            try {
                listOfPlantsFromFile.loadPlantsFromFile(Settings.getInputFilenamePlants(), Settings.getDelimiter());
            } catch (PlantException e) {
                System.err.println("Chyba při načítání souboru: " + e.getMessage());
            }
            listOfPlantsFromFile.printPlants("Seznam rostlin z upraveného souboru: " + Settings.getInputFilenamePlants());
            System.out.println();

            // Test vadných souborů
            listOfPlantsFromFile.clearPlants();
            try {
                listOfPlantsFromFile.loadPlantsFromFile(Settings.getInputFilenamePlantsWrongDate(), Settings.getDelimiter());
            } catch (PlantException e) {
                System.err.println("Chyba při načítání souboru '" + Settings.getInputFilenamePlantsWrongDate() + "': " + e.getMessage());
                System.err.println();
            }

            listOfPlantsFromFile.clearPlants();
            try {
                listOfPlantsFromFile.loadPlantsFromFile(Settings.getInputFilenamePlantsWrongFrequency(), Settings.getDelimiter());
            } catch (PlantException e) {
                System.err.println("Chyba při načítání souboru '" + Settings.getInputFilenamePlantsWrongFrequency() + "': " + e.getMessage());
                // System.err.println();
            }

        } catch (PlantException e) {
            System.err.println(e.getMessage());
        }
    }
}