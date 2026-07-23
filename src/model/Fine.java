package model;

import java.util.List;

public class Fine {
    private String plateNumber;
    private List<Violation> violations;

    public Fine(String plateNumber, List<Violation> violations) {
        this.plateNumber = plateNumber;
        this.violations = violations;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public List<Violation> getViolations() {
        return violations;
    }

    public int getTotalAmount() {

        int total = 0;

        for (Violation violation : violations) {
            total += violation.getViolationAmount();
        }

        return total;
    }
}
