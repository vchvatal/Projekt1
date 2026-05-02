package com.engeto.houseplants;

import java.time.LocalDate;

public class Plant {
    private String name;
    private String notes;
    private LocalDate planted;
    private LocalDate watering;
    private int frequencyOfWatering;

    public Plant(String name, String notes, LocalDate planted, LocalDate watering, int frequencyOfWatering) {
        this.name = name;
        this.notes = notes;
        this.planted = planted;
        this.watering = watering;
        this.frequencyOfWatering = frequencyOfWatering;
    }

    public Plant(String name, int frequencyOfWatering) {
        this.name = name;
        this.frequencyOfWatering = frequencyOfWatering;
        this.watering = LocalDate.now();
        this.planted = LocalDate.now();
        this.notes = "";
    }

    public Plant(String name) {
        this(name,7);
    }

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

    public void setWatering(LocalDate watering) {
        this.watering = watering;
    }

    public int getFrequencyOfWatering() {
        return frequencyOfWatering;
    }

    public void setFrequencyOfWatering(int frequencyOfWatering) {
        this.frequencyOfWatering = frequencyOfWatering;
    }

    @Override
    public String toString () {
        return "Název: " + this.name + " " +
               "Datum poslední zálivky: " + this.planted + " " +
               "Datum doporučené další zálivky: " + this.watering + " " +
               "Frekvence zálivky: " + this.frequencyOfWatering + " " +
               "Poznámky: " + this.notes;
    }

    public String getWateringInfo() {
        return "Název: " + this.name + " Datum poslední zálivky: " + this.watering + " Datum doporučené další zálivky: " + this.watering.plusDays(this.frequencyOfWatering);
    }

    public void doWateringNow() {
        this.watering = LocalDate.now();
    }
}
