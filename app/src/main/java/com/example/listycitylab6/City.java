package com.example.listycitylab6;

/**
 This is a class that defines a city
 */
public class City implements Comparable<Object> {
    private String city;
    private String province;

    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the name of the city
     * @return The province city
     */
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the name of the province
     * @return The province name
     */
    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }
    @Override
    public int compareTo(Object o)
    {
        City city = (City) o;
        return this.city.compareTo(city.getCity());
    }

    /**
     * Compares two cities for equality based on name and province.
     * Required for hasCity() and delete() to work correctly.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        // Checks if both the city name and province name match
        return java.util.Objects.equals(city, city1.city) &&
                java.util.Objects.equals(province, city1.province);
    }

    /**
     * Generates a hash code for the city object.
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(city, province);
    }
}
