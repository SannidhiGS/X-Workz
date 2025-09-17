// File: WeatherRunner.java
package com.xworkz.weather;

import com.xworkz.weather.impl.AccuWeatherImpl;

public class WeatherRunner {
    public static void main(String[] args) {
        WeatherApp weather = new AccuWeatherImpl();
        weather.getCurrentWeather();
        weather.getForecast();
        weather.alertStorm();
    }
}
