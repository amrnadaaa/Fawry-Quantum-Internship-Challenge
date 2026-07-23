package model;

import java.time.LocalDate;

public class Observation {
    private String plateNumber;
    private LocalDate date;
    private CarType carType;
    private boolean SeatbeltFastened;

    public Observation(String plateNumber, LocalDate date, CarType carType, boolean seatbeltFastened, double speed) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        SeatbeltFastened = seatbeltFastened;
        Speed = speed;
    }

    private double Speed;

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public CarType getCarType() {
        return carType;
    }

    public void setCarType(CarType carType) {
        this.carType = carType;
    }

    public boolean isSeatbeltFastened() {
        return SeatbeltFastened;
    }

    public void setSeatbeltFastened(boolean seatbeltFastened) {
        SeatbeltFastened = seatbeltFastened;
    }

    public double getSpeed() {
        return Speed;
    }

    public void setSpeed(double speed) {
        Speed = speed;
    }
}
