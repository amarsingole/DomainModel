package org.example.domainmodel.customer;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class Customer {

    private String aadharCardNumber;
    private String panCardNumber;
    private String firstName;
    private String lastName;

}
