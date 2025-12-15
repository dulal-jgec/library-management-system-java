package Library.service;

import Library.strategy.FacaultyFine;
import Library.strategy.FineStrategy;
import Library.strategy.NoFine;
import Library.strategy.StudentFine;

import java.time.LocalDate;

public class FineService {
    public double calculateFine(String memberType , LocalDate issueDate , LocalDate returnDate){
        FineStrategy strategy ;
        if(memberType.equalsIgnoreCase("STUDENT")){
            strategy = new StudentFine();
        }
        else if ( memberType.equalsIgnoreCase("FACULTY")) {
            strategy = new FacaultyFine();
        }else {
            strategy = new NoFine();
        }
        return strategy.calculateFine(issueDate,returnDate);
    }

}
