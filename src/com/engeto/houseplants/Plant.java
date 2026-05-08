package com.engeto.houseplants;

import com.engeto.houseplants.exception.PlantException;

import java.time.LocalDate;

public class Plant implements Comparable<Plant>{
    private String name;
    private String notes;
    private LocalDate planted;
    private LocalDate watering;
    private int frequencyOfWatering;

    //region Constructors
    public Plant(String name, String notes, LocalDate planted, LocalDate watering, int frequencyOfWatering) throws PlantException {
        this.name = name;
        this.notes = notes;
        this.planted = planted;
        //this.watering = watering;
        setWatering(watering);
        //this.frequencyOfWatering = frequencyOfWatering;
        setFrequencyOfWatering(frequencyOfWatering);

    }

    public Plant(String name, int frequencyOfWatering) throws PlantException{
        this.name = name;
        this.planted = LocalDate.now();
        // this.frequencyOfWatering = frequencyOfWatering;
        setFrequencyOfWatering(frequencyOfWatering);
        //this.watering = LocalDate.now();
        setWatering(LocalDate.now());

        this.notes = "";
    }


    public Plant(String name) throws PlantException{
        this(name,7);
    }
    //endregion

    //region Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDate getPlanted() {
        return planted;
    }

    public void setPlanted(LocalDate planted) {
        this.planted = planted;
    }

    public LocalDate getWatering() {
        return watering;
    }

    public void setWatering(LocalDate watering) throws PlantException {
        if (watering.isBefore(this.planted)) {
            throw new PlantException("Datum poslední zálivky nesmí být starší než datum zasazení rostliny");
        }

        this.watering = watering;
    }

    public int getFrequencyOfWatering() {
        return frequencyOfWatering;
    }

    public void setFrequencyOfWatering(int frequencyOfWatering) throws PlantException {
        if (frequencyOfWatering <= 0) {
            throw new PlantException("Frekvence zalévání musí být kladné číslo");
        }

        this.frequencyOfWatering = frequencyOfWatering;
    }
    //endregion

    /**
     * Metoda vrácí popis objektu třídy Plant (Pokojové rostliny).
     */
    @Override
    public String toString () {
        return "Název: " + this.name + " " +
               "Datum zasazení: " + this.planted + " " +
               "Datum poslední zálivky: " + this.watering + " " +
               "Frekvence zálivky: " + this.frequencyOfWatering + " " +
               "Poznámky: " + this.notes;
    }

    /**
     * Metoda vrací informace název rostliny, datum poslední zálivky, datum doporučené další zálivky.
     */
    public String getWateringInfo() {
        return "Název: " + this.name + " Datum poslední zálivky: " + this.watering + " Datum doporučené další zálivky: " + this.watering.plusDays(this.frequencyOfWatering);
    }

    /**
     * Metoda nastavuje atribut datum poslední zálivky na aktuální datum.
     */
    public void doWateringNow() {
        this.watering = LocalDate.now();
    }

    /**
     * Výchozí řazení seznamu rostlin je podle jména rostliny.
     */
    @Override
    public int compareTo(Plant other) {
        return this.name.compareTo(other.name);
    }
}
