package com.example.domain.requests.cashier;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data

public class MonthTotalSalesCashier {
    @NotNull
    
    private Integer cashierId;

    @NotNull
    
    private Integer year;

    @NotNull
    
    private Integer month;
}
