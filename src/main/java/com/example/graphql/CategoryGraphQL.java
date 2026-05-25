package com.example.graphql;

import java.util.List;

import org.eclipse.microprofile.graphql.Description;
import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Mutation;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.Query;

import com.example.domain.requests.category.CreateCategoryRequest;
import com.example.domain.requests.category.FindAllCategory;
import com.example.domain.requests.category.MonthPriceId;
import com.example.domain.requests.category.MonthPriceMerchant;
import com.example.domain.requests.category.MonthTotalPrice;
import com.example.domain.requests.category.MonthTotalPriceCategory;
import com.example.domain.requests.category.MonthTotalPriceMerchant;
import com.example.domain.requests.category.UpdateCategoryRequest;
import com.example.domain.requests.category.YearPriceId;
import com.example.domain.requests.category.YearPriceMerchant;
import com.example.domain.requests.category.YearTotalPriceCategory;
import com.example.domain.requests.category.YearTotalPriceMerchant;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.api.ApiResponsePagination;
import com.example.domain.response.category.CategoriesMonthPriceResponse;
import com.example.domain.response.category.CategoriesMonthlyTotalPriceResponse;
import com.example.domain.response.category.CategoriesYearPriceResponse;
import com.example.domain.response.category.CategoriesYearlyTotalPriceResponse;
import com.example.domain.response.category.CategoryResponse;
import com.example.domain.response.category.CategoryResponseDeleteAt;
import com.example.service.category.CategoryCommandService;
import com.example.service.category.CategoryQueryService;
import com.example.service.category.stats.CategoryPriceService;
import com.example.service.category.stats.CategoryTotalPriceService;
import com.example.service.category.statsbyid.CategoryPriceByIdService;
import com.example.service.category.statsbyid.CategoryTotalPriceByIdService;
import com.example.service.category.statsbymerchant.CategoryPriceByMerchantService;
import com.example.service.category.statsbymerchant.CategoryTotalPriceByMerchantService;

import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;

@GraphQLApi
public class CategoryGraphQL {

    @Inject
    CategoryQueryService categoryQueryService;

    @Inject
    CategoryCommandService categoryCommandService;

    @Inject
    CategoryTotalPriceService categoryTotalPriceService;

    @Inject
    CategoryTotalPriceByMerchantService categoryTotalPriceByMerchantService;

    @Inject
    CategoryTotalPriceByIdService categoryTotalPriceByIdService;

    @Inject
    CategoryPriceService categoryPriceService;

    @Inject
    CategoryPriceByMerchantService categoryPriceByMerchantService;

    @Inject
    CategoryPriceByIdService categoryPriceByIdService;

    @Query
    @Description("Find all categories paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponsePagination<List<CategoryResponse>>> findAllCategories(
            @Name("request") FindAllCategory request) {
        return categoryQueryService.findAll(request);
    }

    @Query
    @Description("Find active categories paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponsePagination<List<CategoryResponseDeleteAt>>> findActiveCategories(
            @Name("request") FindAllCategory request) {
        return categoryQueryService.findByActive(request);
    }

    @Query
    @Description("Find trashed categories paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<CategoryResponseDeleteAt>>> findTrashedCategories(
            @Name("request") FindAllCategory request) {
        return categoryQueryService.findByTrashed(request);
    }

    @Query
    @Description("Find category by ID")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<CategoryResponse>> findCategoryById(@Name("id") Integer id) {
        return categoryQueryService.findById(id);
    }

    @Query
    @Description("Find monthly total pricing for categories")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesMonthlyTotalPriceResponse>>> findMonthTotalPrice(
            @Name("request") MonthTotalPrice request) {
        return categoryTotalPriceService.findMonthlyTotalPrice(request);
    }

    @Query
    @Description("Find yearly total pricing for categories")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesYearlyTotalPriceResponse>>> findYearTotalPrice(
            @Name("year") Integer year) {
        return categoryTotalPriceService.findYearlyTotalPrice(year);
    }

    @Query
    @Description("Find monthly total pricing by merchant for categories")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesMonthlyTotalPriceResponse>>> findMonthTotalPriceByMerchant(
            @Name("request") MonthTotalPriceMerchant request) {
        return categoryTotalPriceByMerchantService.findMonthlyTotalPriceByMerchant(request);
    }

    @Query
    @Description("Find yearly total pricing by merchant for categories")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesYearlyTotalPriceResponse>>> findYearTotalPriceByMerchant(
            @Name("request") YearTotalPriceMerchant request) {
        return categoryTotalPriceByMerchantService.findYearlyTotalPriceByMerchant(request);
    }

    @Query
    @Description("Find monthly total pricing by category ID")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesMonthlyTotalPriceResponse>>> findMonthTotalPriceById(
            @Name("request") MonthTotalPriceCategory request) {
        return categoryTotalPriceByIdService.findMonthlyTotalPriceById(request);
    }

    @Query
    @Description("Find yearly total pricing by category ID")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesYearlyTotalPriceResponse>>> findYearTotalPriceById(
            @Name("request") YearTotalPriceCategory request) {
        return categoryTotalPriceByIdService.findYearlyTotalPriceById(request);
    }

    @Query
    @Description("Find monthly pricing for categories")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesMonthPriceResponse>>> findMonthPrice(
            @Name("year") Integer year) {
        return categoryPriceService.findMonthPrice(year);
    }

    @Query
    @Description("Find yearly pricing for categories")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesYearPriceResponse>>> findYearPrice(
            @Name("year") Integer year) {
        return categoryPriceService.findYearPrice(year);
    }

    @Query
    @Description("Find monthly pricing by merchant for categories")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesMonthPriceResponse>>> findMonthPriceByMerchant(
            @Name("request") MonthPriceMerchant request) {
        return categoryPriceByMerchantService.findMonthPriceByMerchant(request);
    }

    @Query
    @Description("Find yearly pricing by merchant for categories")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesYearPriceResponse>>> findYearPriceByMerchant(
            @Name("request") YearPriceMerchant request) {
        return categoryPriceByMerchantService.findYearPriceByMerchant(request);
    }

    @Query
    @Description("Find monthly pricing by category ID")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesMonthPriceResponse>>> findMonthPriceById(
            @Name("request") MonthPriceId request) {
        return categoryPriceByIdService.findMonthPriceById(request);
    }

    @Query
    @Description("Find yearly pricing by category ID")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<List<CategoriesYearPriceResponse>>> findYearPriceById(
            @Name("request") YearPriceId request) {
        return categoryPriceByIdService.findYearPriceById(request);
    }

    @Mutation
    @Description("Create a new category")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<CategoryResponse>> createCategory(
            @Name("request") CreateCategoryRequest request) {
        return categoryCommandService.createCategory(request);
    }

    @Mutation
    @Description("Update an existing category")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<CategoryResponse>> updateCategory(
            @Name("id") Integer id,
            @Name("request") UpdateCategoryRequest request) {
        request.setCategoryId(id);
        return categoryCommandService.updateCategory(request);
    }

    @Mutation
    @Description("Trash a category by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<CategoryResponseDeleteAt>> trashCategory(@Name("id") Integer id) {
        return categoryCommandService.trashedCategory(id);
    }

    @Mutation
    @Description("Restore a trashed category by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<CategoryResponseDeleteAt>> restoreCategory(@Name("id") Integer id) {
        return categoryCommandService.restoreCategory(id);
    }

    @Mutation
    @Description("Permanently delete a category by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> deleteCategoryPermanent(@Name("id") Integer id) {
        return categoryCommandService.deleteCategoryPermanent(id);
    }

    @Mutation
    @Description("Restore all trashed categories")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> restoreAllCategories() {
        return categoryCommandService.restoreAllCategories();
    }

    @Mutation
    @Description("Permanently delete all trashed categories")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> deleteAllCategoriesPermanent() {
        return categoryCommandService.deleteAllCategoriesPermanent();
    }
}
