package Ch10;

import java.util.*;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Country> countries = new ArrayList<>();
        List<City> allCities = new ArrayList<>();

        Country egypt = new Country("EGY", "Egypt", "Africa", 1002450, 104000000, 363000, 1);
        Country uk = new Country("GBR", "England", "Europe", 243610, 67000000, 2825208, 4);
        Country usa = new Country("USA", "United States", "North America", 9833517, 331000000, 21427700, 7);
        Country france = new Country("FRA", "France", "Europe", 551695, 67000000, 2715518, 10);
        Country india = new Country("IND", "India", "Asia", 3287263, 1380004385, 2875142, 13);
        Country china = new Country("CHN", "China", "Asia", 9596961, 1402112000, 14342903, 16);
        Country brazil = new Country("BRA", "Brazil", "South America", 8515767, 212559417, 1839758, 19);
        Country germany = new Country("DEU", "Germany", "Europe", 357022, 83166711, 3845630, 22);
        Country japan = new Country("JPN", "Japan", "Asia", 377975, 125960000, 5081770, 25);

        countries.addAll(Arrays.asList(egypt, uk, usa, france, india, china, brazil, germany, japan));

        // Cities
        allCities.addAll(Arrays.asList(
                new City(1, "Cairo", 9500000, "EGY", true),
                new City(2, "Alexandria", 5200000, "EGY", false),
                new City(3, "Giza", 4200000, "EGY", false),
                new City(4, "London", 8900000, "GBR", true),
                new City(5, "Manchester", 553230, "GBR", false),
                new City(6, "Birmingham", 1141816, "GBR", false),
                new City(7, "Washington D.C.", 705749, "USA", true),
                new City(8, "New York", 8419000, "USA", false),
                new City(9, "Los Angeles", 3980000, "USA", false),
                new City(10, "Paris", 2148000, "FRA", true),
                new City(11, "Lyon", 515695, "FRA", false),
                new City(12, "Marseille", 861635, "FRA", false),
                new City(13, "Delhi", 30291000, "IND", true),
                new City(14, "Mumbai", 20185000, "IND", false),
                new City(15, "Bangalore", 12360000, "IND", false),
                new City(16, "Beijing", 21540000, "CHN", true),
                new City(17, "Shanghai", 24800000, "CHN", false),
                new City(18, "Guangzhou", 13500000, "CHN", false),
                new City(19, "Brasilia", 3055149, "BRA", true),
                new City(20, "Sao Paulo", 12300000, "BRA", false),
                new City(21, "Rio de Janeiro", 6748000, "BRA", false),
                new City(22, "Berlin", 3769000, "DEU", true),
                new City(23, "Hamburg", 1841000, "DEU", false),
                new City(24, "Munich", 1472000, "DEU", false),
                new City(25, "Tokyo", 13929286, "JPN", true),
                new City(26, "Osaka", 2691000, "JPN", false),
                new City(27, "Yokohama", 3726167, "JPN", false)));

        assignCitiesToCountries(allCities, countries);

        highestPopulatedCityOfEachCountry(countries);

        mostPopulatedCityOfEachContinent(countries);

        highestPopulatedCapital(allCities);
    }

    private static void assignCitiesToCountries(List<City> allCities, List<Country> countries) {
        allCities.stream()
                .forEach(city -> countries.stream()
                        .filter(country -> city.getCountryCode().equals(country.getCode()))
                        .forEach(country -> country.addCity(city)));
    }

    private static void highestPopulatedCityOfEachCountry(List<Country> countries) {
        System.out.println("Highest populated city of each country:");
        countries.stream()
                .forEach(country -> country.getCities().stream()
                        .max(Comparator.comparingInt(City::getPopulation))
                        .ifPresent(maxCity -> System.out.println(
                                country.getName() + ": " + maxCity.getName() + " (" + maxCity.getPopulation() + ")")));
    }

    private static void mostPopulatedCityOfEachContinent(List<Country> countries) {
        System.out.println("\nMost populated city of each continent:");
        countries.stream()
                .flatMap(country -> country.getCities().stream()
                        .map(city -> new AbstractMap.SimpleEntry<>(country.getContinent(), city)))
                .collect(Collectors.groupingBy(
                        Entry::getKey,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator
                                        .comparingInt((Entry<String, City> e) -> e.getValue().getPopulation())),
                                Optional::get)))
                .forEach((continent, entry) -> {
                    City city = entry.getValue();
                    System.out.println(continent + ": " + city.getName() + " (" + city.getPopulation() + ")");
                });
    }

    private static void highestPopulatedCapital(List<City> allCities) {
        System.out.println("\nHighest populated capital city:");
        allCities.stream()
                .filter(City::isCapital)
                .max(Comparator.comparingInt(City::getPopulation))
                .ifPresent(maxCapital -> System.out.println(
                        maxCapital.getName() + " (" + maxCapital.getPopulation() + ")"));
    }
}
