package rules;

import model.CarType;
import model.Observation;
import model.Violation;

public class privateSpeedRule implements ViolationRule {
    @Override
    public Violation checkRules(Observation observation) {

        if(observation.getCarType()== CarType.Private &&
                observation.getSpeed()>80){

            return new Violation("Private speed exceeded",300);
        }

        return null;
    }

    @Override
    public String RuleName() {
        return "Private Speed Rule";
    }
}
