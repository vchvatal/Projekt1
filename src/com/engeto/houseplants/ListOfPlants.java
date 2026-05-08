package com.engeto.houseplants;

import com.engeto.houseplants.exception.PlantException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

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
     * Metoda pro získání kopie seznamu rostlin.
     */
    public ListOfPlants getCopyOfPlants() {
        return new ListOfPlants(this);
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

    public void sortPlants () {
        plants.sort(null);
    }

    public void sortPlants (Comparator<Plant> comparator) {
        plants.sort(comparator);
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
