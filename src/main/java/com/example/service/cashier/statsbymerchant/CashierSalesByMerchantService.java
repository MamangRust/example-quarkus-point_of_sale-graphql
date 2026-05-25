package com.example.service.cashier.statsbymerchant;

import java.util.List;

import com.example.domain.requests.cashier.MonthCashierMerchantRequest;
import com.example.domain.requests.cashier.YearCashierMerchantRequest;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.cashier.CashierResponseMonthSales;
import com.example.domain.response.cashier.CashierResponseYearSales;

import io.smallrye.mutiny.Uni;

public interface CashierSalesByMerchantService {
    Uni<ApiResponse<List<CashierResponseMonthSales>>> findMonthlyCashierByMerchant(MonthCashierMerchantRequest req);

    Uni<ApiResponse<List<CashierResponseYearSales>>> findYearlyCashierByMerchant(YearCashierMerchantRequest req);
}
