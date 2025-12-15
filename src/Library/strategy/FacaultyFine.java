package Library.strategy;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FacaultyFine implements FineStrategy{
    private static final double FINE_PER_DAY = 1.0;

    @Override
    public double calculateFine(LocalDate issueDate , LocalDate returnDate){
        long days = ChronoUnit.DAYS.between(issueDate,returnDate);
        if(days<=7){
            return  0;
        }
        return (days-7)*FINE_PER_DAY;
    }
}
