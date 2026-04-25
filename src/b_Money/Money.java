package b_Money;

public class Money implements Comparable {
    private int amount;
    private Currency currency;

    /**
     * New Money
     */
    Money(Integer amount, Currency currency) {
        this.amount = amount;
        this.currency = currency;
    }

    /**
     * Return amount of money
     */
    public Integer getAmount() {
        return amount;
    }

    /**
     * Return currency
     */
    public Currency getCurrency() {
        return currency;
    }

    /**
     * String format: "(amount) (currency)"
     */
    public String toString() {
        return amount + " " + currency.getName();
    }

    /**
     * Universal value
     */
    public Integer universalValue() {
        return currency.universalValue(amount);
    }

    /**
     * Compare equality by value
     */
    public Boolean equals(Money other) {
        return this.universalValue().equals(other.universalValue());
    }

    /**
     * Add money
     */
    public Money add(Money other) {
        Integer converted =
                currency.valueInThisCurrency(
                        other.getAmount(),
                        other.getCurrency()
                );

        return new Money(amount + converted, currency);
    }

    /**
     * Subtract money
     */
    public Money sub(Money other) {
        Integer converted =
                currency.valueInThisCurrency(
                        other.getAmount(),
                        other.getCurrency()
                );

        return new Money(amount - converted, currency);
    }

    /**
     * Check zero
     */
    public Boolean isZero() {
        return amount == 0;
    }

    /**
     * Negate money
     */
    public Money negate() {
        return new Money(-amount, currency);
    }

    /**
     * Compare money values
     */
    public int compareTo(Object other) {
        Money otherMoney = (Money) other;
        return this.universalValue().compareTo(otherMoney.universalValue());
    }
}
