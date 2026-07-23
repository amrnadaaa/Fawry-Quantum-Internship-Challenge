package model;

public class Violation {
    private String violationType;
    private double violationAmount;

    public Violation(String violationType, double violationAmount) {
        this.violationType = violationType;
        this.violationAmount = violationAmount;
    }

    public String getViolationType() {
        return violationType;
    }

    public void setViolationType(String violationType) {
        this.violationType = violationType;
    }

    public double getViolationAmount() {
        return violationAmount;
    }

    public void setViolationAmount(double violationAmount) {
        this.violationAmount = violationAmount;
    }
}
