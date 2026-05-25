package com.example.service.category.statsbymerchant;

import java.util.List;

import com.example.domain.requests.category.MonthPriceMerchant;
import com.example.domain.requests.category.YearPriceMerchant;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.category.CategoriesMonthPriceResponse;
import com.example.domain.response.category.CategoriesYearPriceResponse;

import io.smallrye.mutiny.Uni;

public interface CategoryPriceByMerchantService {
    Uni<ApiResponse<List<CategoriesMonthPriceResponse>>> findMonthPriceByMerchant(MonthPriceMerchant req);

    Uni<ApiResponse<List<CategoriesYearPriceResponse>>> findYearPriceByMerchant(YearPriceMerchant req);
}
