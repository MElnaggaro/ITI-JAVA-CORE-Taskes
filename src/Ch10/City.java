package Ch10;

public class City {
    private final int id;
    private final String name;
    private final int population;
    private final String countryCode;
    private final boolean isCapital;

    public City(int id, String name, int population, String countryCode, boolean isCapital) {
        this.id = id;
        this.name = name;
        this.population = population;
        this.countryCode = countryCode;
        this.isCapital = isCapital;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPopulation() {
        return population;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public boolean isCapital() {
        return isCapital;
    }
}
