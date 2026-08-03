package org.example.domainmodel.credit_score;

import lombok.Data;
import lombok.experimental.Accessors;
import org.example.domainmodel.customer.Customer;

import java.time.LocalDate;

@Accessors(chain = true)
@Data
public class CreditScore {

    private int score;
    private LocalDate updatedOn;
    private Customer customer;
}
