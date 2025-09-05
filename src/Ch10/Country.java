package Ch10;

import java.util.*;

public class Country {
    private final String code;
    private final String name;
    private final String continent;
    private final double surfaceArea;
    private final int population;
    private final double gnp;
    private final int capital; // city id
    private final List<City> cities;

    public Country(String code, String name, String continent, double surfaceArea, int population, double gnp,
            int capital) {
        this.code = code;
        this.name = name;
        this.continent = continent;
        this.surfaceArea = surfaceArea;
        this.population = population;
        this.gnp = gnp;
        this.capital = capital;
        this.cities = new ArrayList<>();
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getContinent() {
        return continent;
    }

    public List<City> getCities() {
        return cities;
    }

    public void addCity(City city) {
        cities.add(city);
    }

    public int getCapitalId() {
        return capital;
    }
}
