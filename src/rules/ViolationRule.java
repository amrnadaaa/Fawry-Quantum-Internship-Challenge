package rules;

import model.Observation;
import model.Violation;

public interface ViolationRule {
    Violation checkRules(Observation observation);
    String RuleName();
}
