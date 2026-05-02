import com.engeto.houseplants.Plant;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        Plant plant1 = new Plant("Fíkus");
        Plant plant2 = new Plant("Eukalyptus");

        System.out.println(plant1);
        System.out.println(plant2);

        System.out.println(plant1.getWateringInfo());
        plant2.doWateringNow();
        System.out.println(plant2.getWateringInfo());

    }
}