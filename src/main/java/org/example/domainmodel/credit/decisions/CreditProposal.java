package org.example.domainmodel.credit.decisions;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CreditProposal {
    private String creditProposalNumber;
    private BigDecimal requestedAmount;
    private String status;
    private String approvedBy;
    private LocalDateTime approvedOn;

}
