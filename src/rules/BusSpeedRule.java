package rules;

import model.CarType;
import model.Observation;
import model.Violation;

public class BusSpeedRule implements ViolationRule {
    @Override
    public Violation checkRules(Observation observation) {

        if (observation.getCarType() == CarType.Bus
                && observation.getSpeed() > 70) {

            return new Violation("Bus speed exceeded", 400);
        }

        return null;
    }

    @Override
    public String RuleName() {
        return "Bys Speed Rule";
    }
}
