package rules;

import model.CarType;
import model.Observation;
import model.Violation;

public class TruckSpeedRule implements ViolationRule {
    @Override
    public Violation checkRules(Observation observation) {

        if(observation.getCarType()== CarType.Truck &&
                observation.getSpeed()>60){

            return new Violation("Truck speed exceeded",500);
        }

        return null;
    }

    @Override
    public String RuleName() {
        return "Truck Speed Rule";
    }
}
