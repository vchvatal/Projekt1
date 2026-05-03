import com.engeto.houseplants.Plant;
import com.engeto.houseplants.exception.PlantException;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        try {
            Plant plant1 = new Plant("Fíkus");
            Plant plant2 = new Plant("Eukalyptus");
            Plant plant3 = new Plant("Kopretina","Zakoupeno v zahradnictví", LocalDate.of(2026,3,15),LocalDate.of(2026,3,22),7);

            //plant2.setFrequencyOfWatering(0);
            plant3.setWatering(LocalDate.of(2026,3,15));

            System.out.println(plant1);
            System.out.println(plant2);
            System.out.println(plant3);

            System.out.println(plant1.getWateringInfo());
            plant2.doWateringNow();
            System.out.println(plant2.getWateringInfo());
        } catch (PlantException e) {
            System.out.println(e.getMessage());
        }
    }
}