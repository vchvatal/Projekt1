package com.engeto.houseplants;

public class Settings {
    private static final String INPUT_FILENAME_PLANTS = "resources/kvetiny.txt";
    private static final String INPUT_FILENAME_PLANTS_WRONG_DATE = "resources/kvetiny-spatne-datum.txt";
    private static final String INPUT_FILENAME_PLANTS_WRONG_FREQUENCY = "resources/kvetiny-spatne-frekvence.txt";
    private static final String DELIMITER = "\t";
    private static final int NUMBER_OF_SEGMENTS_FILE_LINE_FLOWERS = 5;

    public static String getInputFilenamePlants() {
        return INPUT_FILENAME_PLANTS;
    }

    public static String getInputFilenamePlantsWrongDate() {
        return INPUT_FILENAME_PLANTS_WRONG_DATE;
    }

    public static String getInputFilenamePlantsWrongFrequency() {
        return INPUT_FILENAME_PLANTS_WRONG_FREQUENCY;
    }

    public static String getDelimiter() {
        return DELIMITER;
    }

    public static int getNumberOfSegmentsFileLineFlowers() {
        return NUMBER_OF_SEGMENTS_FILE_LINE_FLOWERS;
    }

}

