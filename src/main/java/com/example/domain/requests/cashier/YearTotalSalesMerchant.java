package com.example.domain.requests.cashier;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data

public class YearTotalSalesMerchant {
    @NotNull
    
    private Integer merchantId;

    @NotNull
    
    private Integer year;
}
