package com.example.service.cashier;

import java.util.List;

import com.example.domain.requests.cashier.FindAllCashierMerchant;
import com.example.domain.requests.cashier.FindAllCashiers;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.api.ApiResponsePagination;
import com.example.domain.response.cashier.CashierResponse;
import com.example.domain.response.cashier.CashierResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface CashierQueryService {
    Uni<ApiResponsePagination<List<CashierResponse>>> findAll(FindAllCashiers req);

    Uni<ApiResponse<CashierResponse>> findById(Long cashierId);

    Uni<ApiResponsePagination<List<CashierResponseDeleteAt>>> findByActive(FindAllCashiers req);

    Uni<ApiResponsePagination<List<CashierResponseDeleteAt>>> findByTrashed(FindAllCashiers req);

    Uni<ApiResponsePagination<List<CashierResponse>>> findByMerchant(FindAllCashierMerchant req);
}
