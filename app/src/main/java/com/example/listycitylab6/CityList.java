package com.example.listycitylab6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 This is a class that keeps a list of city objects
 */
public class CityList {

    private List<City> cities= new ArrayList<>();

    /**
     * This returns a sorted list of cities
     * @return
        Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This adds a city to the list if the city does not exist
     * @param city The city to add
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Checks if a city exists in the list.
     * @param city The city to check.
     * @return True if exists, false otherwise.
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a city from the list.
     * @param city The city to remove.
     * @throws IllegalArgumentException if the city is not in the list.
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found in list");
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities in the list.
     * @return The count of cities.
     */
    public int countCities() {
        return cities.size();
    }

}
