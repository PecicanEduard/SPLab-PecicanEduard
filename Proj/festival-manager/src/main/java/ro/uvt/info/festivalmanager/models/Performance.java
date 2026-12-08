package ro.uvt.info.festivalmanager.models;

import jakarta.persistence.Entity;

@Entity
public class Performance extends Element {
    private String artistName;
    private int durationMinutes;
    private double cost;

    public Performance() {}

    public Performance(String artistName, int durationMinutes, double cost) {
        this.artistName = artistName;
        this.durationMinutes = durationMinutes;
        this.cost = cost;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public void add(Element element) {}

    @Override
    public void remove(Element element) {}

    @Override
    public Element get(int index) {
        return null;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitPerformance(this);
    }
}