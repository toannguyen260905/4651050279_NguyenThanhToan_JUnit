package b_Money;

public class Currency {
    private String name;
    private Double rate;

    /**
     * New Currency
     * The rate argument of each currency indicates that Currency's "universal" exchange rate.
     */
    Currency(String name, Double rate) {
        this.name = name;
        this.rate = rate;
    }

    /**
     * Convert amount of this Currency to universal currency
     */
    public Integer universalValue(Integer amount) {
        return (int) (amount * rate);
    }

    /**
     * Get currency name
     */
    public String getName() {
        return name;
    }

    /**
     * Get currency rate
     */
    public Double getRate() {
        return rate;
    }

    /**
     * Set new rate
     */
    public void setRate(Double rate) {
        this.rate = rate;
    }

    /**
     * Convert amount from another currency to this currency
     */
    public Integer valueInThisCurrency(Integer amount, Currency othercurrency) {
        Integer universal = othercurrency.universalValue(amount);
        return (int) (universal / this.rate);
    }
}

