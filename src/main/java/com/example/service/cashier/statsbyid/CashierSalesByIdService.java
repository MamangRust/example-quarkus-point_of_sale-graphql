package com.example.service.cashier.statsbyid;

import java.util.List;

import com.example.domain.requests.cashier.MonthCashierIdRequest;
import com.example.domain.requests.cashier.YearCashierIdRequest;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.cashier.CashierResponseMonthSales;
import com.example.domain.response.cashier.CashierResponseYearSales;

import io.smallrye.mutiny.Uni;

public interface CashierSalesByIdService {
    Uni<ApiResponse<List<CashierResponseMonthSales>>> findMonthlyCashierById(MonthCashierIdRequest req);

    Uni<ApiResponse<List<CashierResponseYearSales>>> findYearlyCashierById(YearCashierIdRequest req);
}
