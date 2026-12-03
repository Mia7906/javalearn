package Test;

class Dollar extends Money {
    Dollar(int amount) {
        super(amount);
    }

    Dollar times(int multipier) {
        return new Dollar(amount * multipier);
    }
}


class Franc extends Money {
    Franc(int amount) {
        super(amount);
    }

    Franc times(int multiplier) {
        return new Franc(amount * multiplier);
    }

    public boolean equals(Object object) {
        Money money = (Money) object;
        return amount == money.amount;
    }
}


class Money {
    protected int amount;

    Money(int amount) {
        this.amount = amount;
    }

    public boolean equals(Object object) {
        Money money = (Money) object;
        return amount == money.amount
                && getClass().equals(money.getClass());
    }
}