// File: AccuWeatherImpl.java
package com.xworkz.weather.impl;

import com.xworkz.weather.WeatherApp;

public class AccuWeatherImpl implements WeatherApp {

    @Override
    public void getCurrentWeather() {
        System.out.println("Fetching current weather details...");
    }

    @Override
    public void getForecast() {
        System.out.println("Fetching weather forecast...");
    }

    @Override
    public void alertStorm() {
        System.out.println("Storm alert issued!");
    }
}
