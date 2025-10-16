package com.example.listycity;

import java.util.Objects;

/**
 * This class defines a city
 */
public class City implements Comparable {
    private String city;
    private String province;

    /**
     * Constructor of a City instance. Takes in a city and province
     * @param city string of the city
     * @param province string of the province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * This method returns the city's name
     * @return the city's name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * This method returns the city's province
     * @return the city's province
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * This method overrides the city's compareTo method in order
     * to sort cities by their city name
     * @param o
     * @return integer depending if input city name is ordered higher, lower, or equal to the other city
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }
}