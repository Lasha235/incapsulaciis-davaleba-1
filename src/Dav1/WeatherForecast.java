package Dav1;

public class WeatherForecast {

    private String cityName;
    private double windSpeed;
    private int rainPercentage;
    private boolean raining;
    private boolean cloudy;
    private boolean sunny;

    public WeatherForecast(String cityName, double windSpeed,
                           int rainPercentage, boolean raining,
                           boolean cloudy, boolean sunny) {
        this.cityName = cityName;
        this.windSpeed = windSpeed;
        this.rainPercentage = rainPercentage;
        this.raining = raining;
        this.cloudy = cloudy;
        this.sunny = sunny;
    }

    // get metodebi

    public String getCityName() {
        return cityName;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public int getRainPercentage() {
        return rainPercentage;
    }

    public boolean isRaining() {
        return raining;
    }

    public boolean isCloudy() {
        return cloudy;
    }

    public boolean isSunny() {
        return sunny;
    }

    // set metodebi

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public void setRainPercentage(int rainPercentage) {
        this.rainPercentage = rainPercentage;
    }

    public void setRaining(boolean raining) {
        this.raining = raining;
    }

    public void setCloudy(boolean cloudy) {
        this.cloudy = cloudy;
    }

    public void setSunny(boolean sunny) {
        this.sunny = sunny;
    }


    public void displayWeather() {
        System.out.println("ქალაქი: " + cityName);
        System.out.println("ქარის სიჩქარე: " + windSpeed);
        System.out.println("წვიმის ალბათობა: " + rainPercentage + "%");
        System.out.println("წვიმს: " + raining);
        System.out.println("მოღრუბლულია: " + cloudy);
        System.out.println("მზიანია: " + sunny);
    }

    public boolean recommendWalk() {
        if (raining || rainPercentage > 50 || windSpeed > 30) {
            return false;
        }

        return true;
    }
}
