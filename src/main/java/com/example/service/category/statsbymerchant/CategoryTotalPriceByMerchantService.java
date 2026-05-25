package com.example.service.category.statsbymerchant;

import java.util.List;

import com.example.domain.requests.category.MonthTotalPriceMerchant;
import com.example.domain.requests.category.YearTotalPriceMerchant;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.category.CategoriesMonthlyTotalPriceResponse;
import com.example.domain.response.category.CategoriesYearlyTotalPriceResponse;

import io.smallrye.mutiny.Uni;

public interface CategoryTotalPriceByMerchantService {
    Uni<ApiResponse<List<CategoriesMonthlyTotalPriceResponse>>> findMonthlyTotalPriceByMerchant(
            MonthTotalPriceMerchant req);

    Uni<ApiResponse<List<CategoriesYearlyTotalPriceResponse>>> findYearlyTotalPriceByMerchant(
            YearTotalPriceMerchant req);
}
