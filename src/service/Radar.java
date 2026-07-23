package service;

import model.Fine;
import model.Observation;
import model.Violation;
import rules.SeatbeltRule;
import rules.TruckSpeedRule;
import rules.ViolationRule;
import rules.privateSpeedRule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Radar {
    private List<ViolationRule> rules;
    private List<Fine> fines;
    private Map<String, Integer> violatedRulesCount;

    public Radar(List<ViolationRule> rules) {
        this.rules = rules;
        this.fines = new ArrayList<>();
        this.violatedRulesCount = new HashMap<>();
    }

    public Fine process(Observation observation) {

        List<Violation> violations = new ArrayList<>();

        for (ViolationRule rule : rules) {

            Violation violation = rule.checkRules(observation);

            if (violation != null) {

                violations.add(violation);

                violatedRulesCount.put(
                        rule.RuleName(),
                        violatedRulesCount.getOrDefault(rule.RuleName(), 0) + 1
                );
            }
        }

        if (violations.isEmpty()) {
            return null;
        }

        Fine fine = new Fine(observation.getPlateNumber(), violations);

        fines.add(fine);

        return fine;
    }

    // Requirement: get all fines
    public List<Fine> getAllPossibleFines() {
        return fines;
    }

    // Requirement: get violated rules with count
    public Map<String, Integer> getViolatedRulesCount() {
        return violatedRulesCount;
    }
}
