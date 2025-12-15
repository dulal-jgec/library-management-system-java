package Library.strategy;

import java.time.LocalDate;

public interface FineStrategy {

        double calculateFine(LocalDate issueDate , LocalDate returnDate);

}
