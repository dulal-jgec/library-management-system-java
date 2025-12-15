package Library.strategy;

import java.time.LocalDate;

public class NoFine implements FineStrategy {

    @Override
    public double calculateFine(LocalDate issueDate, LocalDate returnDate) {
        return 0.0;
    }
}
