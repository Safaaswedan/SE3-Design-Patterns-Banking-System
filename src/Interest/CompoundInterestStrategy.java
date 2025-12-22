package Interest;

public class CompoundInterestStrategy implements InterestStrategy {
    @Override
    public double calculate(double balance) {
        return balance * 0.05 + 25;
    }
}
