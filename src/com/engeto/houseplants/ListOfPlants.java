package com.engeto.houseplants;

import com.engeto.houseplants.exception.PlantException;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ListOfPlants {
    private List<Plant> plants;

    //region Constructors
    public ListOfPlants() {
        this.plants = new ArrayList<>();
    }

    public ListOfPlants(ListOfPlants oldListOfPlants) {
        this.plants = new ArrayList<>(oldListOfPlants.plants);
    }

    public ListOfPlants(List<Plant> oldList) {
        this.plants = new ArrayList<>(oldList);
    }
    //endregion

    //region Getters and Setters
    public void setPlants(List<Plant> plants) {
        this.plants = plants;
    }
    //endregion

    /**
     * Metoda pro přidání rostliny do seznamu rostlin.
     */
    public void addPlant(Plant plant) {
        this.plants.add(plant);
    }

    /**
     * Metoda pro získání rostliny ze seznamu rostlin.
     */
    public Plant getPlant(int index) {
        return this.plants.get(index);
    }

    /**
     * Metoda pro odebrání rostliny ze seznamu rostlin.
     */
    public void removePlant(Plant plant) {
        this.plants.remove(plant);
    }

    /**
     * Metodat pro odebrání rostliny ze seznamu rostlin na zadaném indexu
     */
    public void removePlant(int index) {
        this.plants.remove(index);
    }

    /**
     * Metoda pro získání kopie seznamu rostlin.
     */
    public ListOfPlants getCopyOfPlants() {
        return new ListOfPlants(this);
    }

    /**
     * Metoda pro výpis informace o zálivce seznamu rostlin.
     */
    public void printWateringInfo() {
        for (Plant plant : this.plants) {
            System.out.println(plant.getWateringInfo());
        }
    }

    /**
     * Metoda na vymazání seznamu rostlin.
     */
    public void clearPlants() {
        this.plants.clear();
    }

    /**
     * Metoda pro získání seznamu rostlin, které je třeba zalít.
     */
    public ListOfPlants getPlantsBeWatered() {
        List<Plant> plantsToBeWatered = new ArrayList<>();

        for (Plant plant : this.plants) {
            if (plant.getWatering().plusDays(plant.getFrequencyOfWatering()).isAfter(LocalDate.now())
                || plant.getWatering().plusDays(plant.getFrequencyOfWatering()).isEqual(LocalDate.now())) {
                plantsToBeWatered.add(plant);
            }
        }
        return new ListOfPlants(plantsToBeWatered);
    }

    /**
     * Metoda pro defaultní setřídění seznamu rostlin.
     */
    public void sortPlants () {
        plants.sort(null);
    }

    /**
     * Metoda pro volitelné setřídění seznamu rostlin.
     */
    public void sortPlants (Comparator<Plant> comparator) {
        plants.sort(comparator);
    }

    /**
     * Metoda pro kontrolní výpis obsahu souboru se seznamem rostlin.
     */
    public void printContentFromFile(String fileName) throws PlantException {
        try(Scanner scanner = new Scanner(new BufferedReader(new FileReader(fileName)))) {
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            throw new PlantException("Soubor " + fileName + " nebyl nalezen.\n" + e.getLocalizedMessage());
        }
    }

    /**
     * Metoda pro načtení souboru se seznamem rostlin.
     */
    public void loadPlantsFromFile(String fileName, String delimiter) throws PlantException {
        int lineNumber = 0;
        try (Scanner scanner = new Scanner(new BufferedReader(new FileReader(fileName)))) {
            String line;

            while (scanner.hasNextLine()) {
                lineNumber++;
                line = scanner.nextLine();
                String[] parts = line.split(delimiter);
                Plant plant = parsePlant(parts, lineNumber, line);
                addPlant(plant);
            }
        } catch (FileNotFoundException e) {
            throw new PlantException("Soubor " + fileName + " nebyl nalezen.\n" + e.getLocalizedMessage());
        } catch (IOException e) {
            throw new PlantException("Chyba při čtení souboru " + lineNumber + ":\n" + e.getLocalizedMessage());
        } catch (IllegalArgumentException e) {
            throw new PlantException("Neplatné údaje v souboru na řádku " + lineNumber + ":\n" + e.getLocalizedMessage());
        } catch (DateTimeParseException e) {
            throw new PlantException("Špatný formát datumu na řádku " + lineNumber + ":\n" + e.getLocalizedMessage());
        } catch (Exception e) {
            throw new PlantException("Neznámá chyba na řádku: " + lineNumber + ":\n" + e.getLocalizedMessage());
        }
    }

    private static Plant parsePlant(String[] parts, int lineNumber, String line) throws PlantException {
        if (parts.length < Settings.getNumberOfSegmentsFileLineFlowers()) {
            throw new PlantException(
                    "Špatný formát vstupního souboru: Nesprávný počet položek na řádku číslo"
                            + lineNumber + ": "+ line +"!");
        }

        String name = parts[0];
        String notes = parts[1];
        int frequencyOfWatering = Integer.parseInt(parts[2]);
        LocalDate watering = LocalDate.parse(parts[3]);
        LocalDate planted = LocalDate.parse(parts[4]);

        return new Plant(name, notes, planted, watering, frequencyOfWatering);
    }

    public void savePlantsToFile(String filename, String delimiter) throws PlantException {
        try (PrintWriter writer = new PrintWriter(filename)) {
            for (Plant plant : plants) {
                writer.println(plant.getName() + delimiter
                                + plant.getNotes() + delimiter
                                + plant.getFrequencyOfWatering() + delimiter
                                + plant.getWatering() + delimiter
                                + plant.getPlanted() + delimiter);
            }
        } catch (IOException e) {
            throw new PlantException("Chyba při zápisu do souboru `" + filename + "`: " + e.getMessage());
        }
    }

    /**
     * Metoda pro výpis seznamu rostlin
     */
    public void printPlants(String titul) {
        System.out.println(titul);
        for (Plant plant : plants) {
            System.out.println(plant);
        }
    }
}
