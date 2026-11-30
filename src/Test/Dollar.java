package Test;

public class Dollar {
    Dollar(int amount){
        this.amount = amount;
    }

Dollar times(int multipier){
        return new Dollar(amount * multipier);
}

int amount;


    public boolean equals(Object object) {
Dollar dollar = (Dollar)object;
    return amount==dollar.amount;
    }
}
