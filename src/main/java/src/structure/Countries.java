package src.structure;

public class Countries {

    private String country;
    private int count;

    public int getCount() {
        return count;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return "country: " + this.country + ", count: " + this.count;
    }
}