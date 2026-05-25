package com.example.domain.requests.category;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data

public class MonthPriceId {
    @NotNull
    
    private Integer categoryId;

    @NotNull
    
    private Integer year;
}
