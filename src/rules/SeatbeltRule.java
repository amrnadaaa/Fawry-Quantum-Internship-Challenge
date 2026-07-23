package rules;

import model.Observation;
import model.Violation;

public class SeatbeltRule implements ViolationRule {
    @Override
    public Violation checkRules(Observation observation) {
       if(!observation.isSeatbeltFastened())
       {
           return new Violation("Seatbelt not fastned",100);
       }return null;
    }

    @Override
    public String RuleName() {
        return "Seatbelt Rule";
    }
}
