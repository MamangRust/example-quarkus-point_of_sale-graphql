package com.example.graphql;

import java.util.List;

import org.eclipse.microprofile.graphql.Description;
import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Mutation;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.Query;

import com.example.domain.requests.merchant.CreateMerchantRequest;
import com.example.domain.requests.merchant.FindAllMerchants;
import com.example.domain.requests.merchant.UpdateMerchantRequest;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.api.ApiResponsePagination;
import com.example.domain.response.merchant.MerchantResponse;
import com.example.domain.response.merchant.MerchantResponseDeleteAt;
import com.example.service.merchant.MerchantCommandService;
import com.example.service.merchant.MerchantQueryService;

import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;

@GraphQLApi
public class MerchantGraphQL {

    @Inject
    MerchantQueryService merchantQueryService;

    @Inject
    MerchantCommandService merchantCommandService;

    @Query
    @Description("Find all merchants paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<MerchantResponse>>> findAllMerchants(
            @Name("request") FindAllMerchants request) {
        return merchantQueryService.findAll(request);
    }

    @Query
    @Description("Find active merchants paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<MerchantResponseDeleteAt>>> findActiveMerchants(
            @Name("request") FindAllMerchants request) {
        return merchantQueryService.findByActive(request);
    }

    @Query
    @Description("Find trashed merchants paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<MerchantResponseDeleteAt>>> findTrashedMerchants(
            @Name("request") FindAllMerchants request) {
        return merchantQueryService.findByTrashed(request);
    }

    @Query
    @Description("Find merchant by ID")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<MerchantResponse>> findMerchantById(@Name("id") Integer id) {
        return merchantQueryService.findById(id);
    }

    @Mutation
    @Description("Create a new merchant")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<MerchantResponse>> createMerchant(
            @Name("request") CreateMerchantRequest request) {
        return merchantCommandService.createMerchant(request);
    }

    @Mutation
    @Description("Update an existing merchant")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<MerchantResponse>> updateMerchant(
            @Name("id") Integer id,
            @Name("request") UpdateMerchantRequest request) {
        request.setMerchantId(id);
        return merchantCommandService.updateMerchant(request);
    }

    @Mutation
    @Description("Trash a merchant by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<MerchantResponseDeleteAt>> trashMerchant(@Name("id") Integer id) {
        return merchantCommandService.trashedMerchant(id);
    }

    @Mutation
    @Description("Restore a trashed merchant by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<MerchantResponseDeleteAt>> restoreMerchant(@Name("id") Integer id) {
        return merchantCommandService.restoreMerchant(id);
    }

    @Mutation
    @Description("Permanently delete a merchant by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> deleteMerchantPermanent(@Name("id") Integer id) {
        return merchantCommandService.deleteMerchantPermanent(id);
    }

    @Mutation
    @Description("Restore all trashed merchants")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> restoreAllMerchant() {
        return merchantCommandService.restoreAllMerchant();
    }

    @Mutation
    @Description("Permanently delete all trashed merchants")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> deleteAllMerchantPermanent() {
        return merchantCommandService.deleteAllMerchantPermanent();
    }
}
