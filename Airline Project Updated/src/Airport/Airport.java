package Airport;

/**
 * This is the parent class
 */
public abstract class Airport {
    private String cityName;
    private String airportCode;

    /**
     * The basic constructor which assembles a Airport object specific to the params passed in
     * @param cityName
     * @param airportCode
     */
    public Airport(String cityName, String airportCode) {
        if (cityName == null || cityName.isBlank() || airportCode == null || airportCode.isBlank()) {
            throw new IllegalArgumentException("Bad Params, Airport Constructor");
        }
        this.cityName = cityName;
        this.airportCode = airportCode;
    }

    /**
     * returns city name
     * @return
     */
    public String getCityName() {
        return cityName;
    }

    /**
     * returns the airport code
     * @return
     */
    public String getAirportCode() {
        return airportCode;
    }
}
