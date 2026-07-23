import model.CarType;
import model.Fine;
import model.Observation;
import rules.SeatbeltRule;
import rules.TruckSpeedRule;
import rules.ViolationRule;
import rules.privateSpeedRule;
import service.Radar;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<ViolationRule> rules = new ArrayList<>();

        rules.add(new SeatbeltRule());
        rules.add(new privateSpeedRule());
        rules.add(new TruckSpeedRule());

        Radar radar = new Radar(rules);

        Observation observation = new Observation(
                "ABC123",
                LocalDate.now(),
                CarType.Private,
                false,
                90
        );

        radar.process(observation);

        for (Fine fine : radar.getAllPossibleFines()) {

            System.out.println("Traffic fine for car " + fine.getPlateNumber());
            System.out.println("Total amount: " + fine.getTotalAmount() + " EGP");
            System.out.println("Violations:");

            fine.getViolations().forEach(v ->
                    System.out.println("- " + v.getViolationType()
                            + " : " + v.getViolationAmount() + " EGP"));

            System.out.println();
        }

        // Requirement 2: Get all violated rules with count
        System.out.println("Violated Rules:");

        for (Map.Entry<String, Integer> entry : radar.getViolatedRulesCount().entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}