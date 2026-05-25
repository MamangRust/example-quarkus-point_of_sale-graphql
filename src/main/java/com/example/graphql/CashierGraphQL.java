package com.example.graphql;

import java.util.List;

import com.example.domain.requests.cashier.CreateCashierRequest;
import com.example.domain.requests.cashier.FindAllCashierMerchant;
import com.example.domain.requests.cashier.FindAllCashiers;
import com.example.domain.requests.cashier.UpdateCashierRequest;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.api.ApiResponsePagination;
import com.example.domain.response.cashier.CashierResponse;
import com.example.domain.response.cashier.CashierResponseDeleteAt;
import com.example.service.cashier.CashierCommandService;
import com.example.service.cashier.CashierQueryService;

import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import org.eclipse.microprofile.graphql.*;

@GraphQLApi
public class CashierGraphQL {

    @Inject
    CashierQueryService cashierQueryService;

    @Inject
    CashierCommandService cashierCommandService;

    @Query
    @Description("Find all cashiers paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<CashierResponse>>> findAllCashiers(@Name("request") FindAllCashiers request) {
        return cashierQueryService.findAll(request);
    }

    @Query
    @Description("Find active cashiers paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<CashierResponseDeleteAt>>> findActiveCashiers(
            @Name("request") FindAllCashiers request) {
        return cashierQueryService.findByActive(request);
    }

    @Query
    @Description("Find trashed cashiers paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<CashierResponseDeleteAt>>> findTrashedCashiers(
            @Name("request") FindAllCashiers request) {
        return cashierQueryService.findByTrashed(request);
    }

    @Query
    @Description("Find cashier by ID")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<CashierResponse>> findCashierById(@Name("id") Long id) {
        return cashierQueryService.findById(id);
    }

    @Query
    @Description("Find cashiers by merchant")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<CashierResponse>>> findCashiersByMerchant(
            @Name("request") FindAllCashierMerchant request) {
        return cashierQueryService.findByMerchant(request);
    }

    @Mutation
    @Description("Create a new cashier")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<CashierResponse>> createCashier(@Name("request") CreateCashierRequest request) {
        return cashierCommandService.createCashier(request);
    }

    @Mutation
    @Description("Update an existing cashier")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<CashierResponse>> updateCashier(@Name("id") Long id,
            @Name("request") UpdateCashierRequest request) {
        request.setCashierId(id.intValue());
        return cashierCommandService.updateCashier(request);
    }

    @Mutation
    @Description("Trash a cashier by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<CashierResponseDeleteAt>> trashCashier(@Name("id") Long id) {
        return cashierCommandService.trashedCashier(id);
    }

    @Mutation
    @Description("Restore a trashed cashier by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<CashierResponseDeleteAt>> restoreCashier(@Name("id") Long id) {
        return cashierCommandService.restoreCashier(id);
    }

    @Mutation
    @Description("Permanently delete a cashier by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> deleteCashierPermanent(@Name("id") Long id) {
        return cashierCommandService.deleteCashierPermanent(id);
    }

    @Mutation
    @Description("Restore all trashed cashiers")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> restoreAllCashier() {
        return cashierCommandService.restoreAllCashier();
    }

    @Mutation
    @Description("Permanently delete all trashed cashiers")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> deleteAllCashierPermanent() {
        return cashierCommandService.deleteAllCashierPermanent();
    }
}
