import java.util.Arrays;

public  class MesameDavaleba {


    public static void main(String[] args) {
        String month = "December";
        int[] temperature = {5, 10, 15, 20};
        WeatherStats weatherStats = new WeatherStats(month, temperature);
        System.out.println(weatherStats.getMini());
        System.out.println(weatherStats.getMax());
        System.out.println(weatherStats.getAverage());
    }

     static class WeatherStats {

        String month;
        int[] temperature;

        public WeatherStats(String month, int[] temperature) {
            this.month = month;
            this.temperature = temperature;
        }
        public  int getMini (){
            return Arrays.stream(temperature).min().getAsInt();
        }

    public  int getMax(){
        return Arrays.stream(temperature).max().getAsInt();
    }
    public  double getAverage(){
            return Arrays.stream(temperature).average().getAsDouble();
    }
}
}