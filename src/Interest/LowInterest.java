package Interest;


public class LowInterest implements InterestStrategy {
    @Override
    public double calculate(double balance) {
        return balance * 0.02;
    }
}

