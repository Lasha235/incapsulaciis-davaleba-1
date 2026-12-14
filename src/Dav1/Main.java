package Dav1;

public class Main {
    public static void main(String[] args) {

        WeatherForecast weather = new WeatherForecast(
                "Tbilisi", 10, 20,
                false, false, true
        );

        weather.displayWeather();

        if (weather.recommendWalk()) {
            System.out.println("სასეირნოდ წასვლა რეკომენდებულია!");
        } else {
            System.out.println("სასეირნოდ წასვლა არ არის რეკომენდებული!");
        }
    }
}