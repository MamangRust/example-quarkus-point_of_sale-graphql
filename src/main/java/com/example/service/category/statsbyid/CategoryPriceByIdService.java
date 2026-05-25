package com.example.service.category.statsbyid;

import java.util.List;

import com.example.domain.requests.category.MonthPriceId;
import com.example.domain.requests.category.YearPriceId;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.category.CategoriesMonthPriceResponse;
import com.example.domain.response.category.CategoriesYearPriceResponse;

import io.smallrye.mutiny.Uni;

public interface CategoryPriceByIdService {
    Uni<ApiResponse<List<CategoriesMonthPriceResponse>>> findMonthPriceById(MonthPriceId req);

    Uni<ApiResponse<List<CategoriesYearPriceResponse>>> findYearPriceById(YearPriceId req);
}
