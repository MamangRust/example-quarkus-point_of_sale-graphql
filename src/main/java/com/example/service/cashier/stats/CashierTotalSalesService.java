package com.example.service.cashier.stats;

import java.util.List;

import com.example.domain.requests.cashier.MonthTotalSales;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.cashier.CashierResponseMonthTotalSales;
import com.example.domain.response.cashier.CashierResponseYearTotalSales;

import io.smallrye.mutiny.Uni;

public interface CashierTotalSalesService {
    Uni<ApiResponse<List<CashierResponseMonthTotalSales>>> findMonthlyTotalSales(MonthTotalSales req);

    Uni<ApiResponse<List<CashierResponseYearTotalSales>>> findYearlyTotalSales(Integer year);
}
