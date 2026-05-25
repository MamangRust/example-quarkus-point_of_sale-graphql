package com.example.service.cashier;

import com.example.domain.requests.cashier.CreateCashierRequest;
import com.example.domain.requests.cashier.UpdateCashierRequest;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.cashier.CashierResponse;
import com.example.domain.response.cashier.CashierResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface CashierCommandService {
    Uni<ApiResponse<CashierResponse>> createCashier(CreateCashierRequest req);

    Uni<ApiResponse<CashierResponse>> updateCashier(UpdateCashierRequest req);

    Uni<ApiResponse<CashierResponseDeleteAt>> trashedCashier(Long cashierId);

    Uni<ApiResponse<CashierResponseDeleteAt>> restoreCashier(Long cashierId);

    Uni<ApiResponse<Boolean>> deleteCashierPermanent(Long cashierId);

    Uni<ApiResponse<Boolean>> restoreAllCashier();

    Uni<ApiResponse<Boolean>> deleteAllCashierPermanent();
}
