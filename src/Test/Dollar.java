package Test;

public class Dollar {
    Dollar(int amount) {
        this.amount = amount;
    }

    Dollar times(int multipier) {
        return new Dollar(amount * multipier);
    }

    private int amount;


    public boolean equals(Object object) {
        Dollar dollar = (Dollar) object;
        return amount == dollar.amount;
    }
}


class Franc {
    private int amount;
    Franc(int amount){
        this.amount = amount;
    }

Franc times(int multiplier){
        return new Franc(amount * multiplier);
}

public boolean equals(Object object){
        Franc franc =(Franc) object;
        return amount == franc.amount;
}
}
