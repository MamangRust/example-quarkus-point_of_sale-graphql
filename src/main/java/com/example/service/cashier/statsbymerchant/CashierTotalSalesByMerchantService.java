package com.example.service.cashier.statsbymerchant;

import java.util.List;

import com.example.domain.requests.cashier.MonthTotalSalesMerchant;
import com.example.domain.requests.cashier.YearTotalSalesMerchant;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.cashier.CashierResponseMonthTotalSales;
import com.example.domain.response.cashier.CashierResponseYearTotalSales;

import io.smallrye.mutiny.Uni;

public interface CashierTotalSalesByMerchantService {
    Uni<ApiResponse<List<CashierResponseMonthTotalSales>>> findMonthlyTotalSalesByMerchant(MonthTotalSalesMerchant req);

    Uni<ApiResponse<List<CashierResponseYearTotalSales>>> findYearlyTotalSalesByMerchant(YearTotalSalesMerchant req);
}
