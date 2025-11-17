public class ConversorTemperatura {

    private Double celsius;
    private Double fahrenheit;

    public ConversorTemperatura(Double celsius, Double fahrenheit) {
        this.celsius = celsius;
        this.fahrenheit = fahrenheit;
    }

    public Double getCelsius() {
        return celsius;
    }

    public void setCelsius(Double celsius) {
        this.celsius = celsius;
    }

    public Double getFahrenheit() {
        return fahrenheit;
    }

    public void setFahrenheit(Double fahrenheit) {
        this.fahrenheit = fahrenheit;
    }

    public Double celsiusToFahrenheit() {
        return (this.celsius * 9/5) + 32;
    }

    public Double fahrenheitToCelsius() {
        return (this.fahrenheit - 32) * 5/9;
    }

    
  


}
