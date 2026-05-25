package com.example.graphql;

import java.util.List;

import org.eclipse.microprofile.graphql.Description;
import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Mutation;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.Query;

import com.example.domain.requests.transactions.CreateTransactionRequest;
import com.example.domain.requests.transactions.FindAllTransactionByMerchantRequest;
import com.example.domain.requests.transactions.FindAllTransactionRequest;
import com.example.domain.requests.transactions.MonthAmountTransactionMerchant;
import com.example.domain.requests.transactions.MonthAmountTransactionRequest;
import com.example.domain.requests.transactions.MonthMethodTransactionMerchantRequest;
import com.example.domain.requests.transactions.MonthMethodTransactionRequest;
import com.example.domain.requests.transactions.UpdateTransactionRequest;
import com.example.domain.requests.transactions.YearAmountTransactionMerchant;
import com.example.domain.requests.transactions.YearMethodTransactionMerchantRequest;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.api.ApiResponsePagination;
import com.example.domain.response.transaction.TransactionMonthlyAmountFailedResponse;
import com.example.domain.response.transaction.TransactionMonthlyAmountSuccessResponse;
import com.example.domain.response.transaction.TransactionMonthlyMethodResponse;
import com.example.domain.response.transaction.TransactionResponse;
import com.example.domain.response.transaction.TransactionResponseDeleteAt;
import com.example.domain.response.transaction.TransactionYearlyAmountFailedResponse;
import com.example.domain.response.transaction.TransactionYearlyAmountSuccessResponse;
import com.example.domain.response.transaction.TransactionYearlyMethodResponse;
import com.example.service.transaction.TransactionCommandService;
import com.example.service.transaction.TransactionQueryService;
import com.example.service.transaction.stats.TransactionAmountService;
import com.example.service.transaction.stats.TransactionMethodService;
import com.example.service.transaction.statsbymerchant.TransactionAmountByMerchantService;
import com.example.service.transaction.statsbymerchant.TransactionMethodByMerchantService;

import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;

@GraphQLApi
public class TransactionGraphQL {

    @Inject
    TransactionQueryService transactionQueryService;

    @Inject
    TransactionCommandService transactionCommandService;

    @Inject
    TransactionAmountService transactionAmountService;

    @Inject
    TransactionMethodService transactionMethodService;

    @Inject
    TransactionAmountByMerchantService transactionAmountByMerchantService;

    @Inject
    TransactionMethodByMerchantService transactionMethodByMerchantService;

    @Query
    @Description("Find all transactions paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<TransactionResponse>>> findAllTransactions(
            @Name("request") FindAllTransactionRequest request) {
        return transactionQueryService.findAllTransactions(request);
    }

    @Query
    @Description("Find active transactions paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<TransactionResponseDeleteAt>>> findActiveTransactions(
            @Name("request") FindAllTransactionRequest request) {
        return transactionQueryService.findByActive(request);
    }

    @Query
    @Description("Find trashed transactions paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<TransactionResponseDeleteAt>>> findTrashedTransactions(
            @Name("request") FindAllTransactionRequest request) {
        return transactionQueryService.findByTrashed(request);
    }

    @Query
    @Description("Find transaction by ID")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<TransactionResponse>> findTransactionById(@Name("id") Integer id) {
        return transactionQueryService.findById(id);
    }

    @Query
    @Description("Find transactions by merchant paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<TransactionResponse>>> findTransactionsByMerchant(
            @Name("request") FindAllTransactionByMerchantRequest request) {
        return transactionQueryService.findByMerchant(request);
    }

    @Query
    @Description("Get monthly successful transaction amounts")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionMonthlyAmountSuccessResponse>>> getMonthlyAmountSuccess(
            @Name("request") MonthAmountTransactionRequest request) {
        return transactionAmountService.findMonthlyAmountSuccess(request);
    }

    @Query
    @Description("Get yearly successful transaction amounts")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionYearlyAmountSuccessResponse>>> getYearlyAmountSuccess(
            @Name("year") Integer year) {
        return transactionAmountService.findYearlyAmountSuccess(year);
    }

    @Query
    @Description("Get monthly failed transaction amounts")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionMonthlyAmountFailedResponse>>> getMonthlyAmountFailed(
            @Name("request") MonthAmountTransactionRequest request) {
        return transactionAmountService.findMonthlyAmountFailed(request);
    }

    @Query
    @Description("Get yearly failed transaction amounts")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionYearlyAmountFailedResponse>>> getYearlyAmountFailed(
            @Name("year") Integer year) {
        return transactionAmountService.findYearlyAmountFailed(year);
    }

    @Query
    @Description("Get monthly successful transaction amounts by merchant")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionMonthlyAmountSuccessResponse>>> getMonthlyAmountSuccessByMerchant(
            @Name("request") MonthAmountTransactionMerchant request) {
        return transactionAmountByMerchantService.findMonthlyAmountSuccessByMerchant(request);
    }

    @Query
    @Description("Get yearly successful transaction amounts by merchant")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionYearlyAmountSuccessResponse>>> getYearlyAmountSuccessByMerchant(
            @Name("request") YearAmountTransactionMerchant request) {
        return transactionAmountByMerchantService.findYearlyAmountSuccessByMerchant(request);
    }

    @Query
    @Description("Get monthly failed transaction amounts by merchant")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionMonthlyAmountFailedResponse>>> getMonthlyAmountFailedByMerchant(
            @Name("request") MonthAmountTransactionMerchant request) {
        return transactionAmountByMerchantService.findMonthlyAmountFailedByMerchant(request);
    }

    @Query
    @Description("Get yearly failed transaction amounts by merchant")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionYearlyAmountFailedResponse>>> getYearlyAmountFailedByMerchant(
            @Name("request") YearAmountTransactionMerchant request) {
        return transactionAmountByMerchantService.findYearlyAmountFailedByMerchant(request);
    }

    @Query
    @Description("Get monthly successful transaction methods")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionMonthlyMethodResponse>>> getMonthlyMethodSuccess(
            @Name("request") MonthMethodTransactionRequest request) {
        return transactionMethodService.findMonthlyMethodSuccess(request);
    }

    @Query
    @Description("Get yearly successful transaction methods")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionYearlyMethodResponse>>> getYearlyMethodSuccess(
            @Name("year") Integer year) {
        return transactionMethodService.findYearlyMethodSuccess(year);
    }

    @Query
    @Description("Get monthly failed transaction methods")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionMonthlyMethodResponse>>> getMonthlyMethodFailed(
            @Name("request") MonthMethodTransactionRequest request) {
        return transactionMethodService.findMonthlyMethodFailed(request);
    }

    @Query
    @Description("Get yearly failed transaction methods")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionYearlyMethodResponse>>> getYearlyMethodFailed(
            @Name("year") Integer year) {
        return transactionMethodService.findYearlyMethodFailed(year);
    }

    @Query
    @Description("Get monthly successful transaction methods by merchant")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionMonthlyMethodResponse>>> getMonthlyMethodByMerchantSuccess(
            @Name("request") MonthMethodTransactionMerchantRequest request) {
        return transactionMethodByMerchantService.findMonthlyMethodByMerchantSuccess(request);
    }

    @Query
    @Description("Get yearly successful transaction methods by merchant")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionYearlyMethodResponse>>> getYearlyMethodByMerchantSuccess(
            @Name("request") YearMethodTransactionMerchantRequest request) {
        return transactionMethodByMerchantService.findYearlyMethodByMerchantSuccess(request);
    }

    @Query
    @Description("Get monthly failed transaction methods by merchant")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionMonthlyMethodResponse>>> getMonthlyMethodByMerchantFailed(
            @Name("request") MonthMethodTransactionMerchantRequest request) {
        return transactionMethodByMerchantService.findMonthlyMethodByMerchantFailed(request);
    }

    @Query
    @Description("Get yearly failed transaction methods by merchant")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponse<List<TransactionYearlyMethodResponse>>> getYearlyMethodByMerchantFailed(
            @Name("request") YearMethodTransactionMerchantRequest request) {
        return transactionMethodByMerchantService.findYearlyMethodByMerchantFailed(request);
    }

    @Mutation
    @Description("Create a new transaction")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<TransactionResponse>> createTransaction(
            @Name("request") CreateTransactionRequest request) {
        return transactionCommandService.create(request);
    }

    @Mutation
    @Description("Update an existing transaction")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<TransactionResponse>> updateTransaction(
            @Name("id") Integer id,
            @Name("request") UpdateTransactionRequest request) {
        request.setTransactionID(id);
        return transactionCommandService.update(request);
    }

    @Mutation
    @Description("Trash a transaction by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<TransactionResponseDeleteAt>> trashTransaction(@Name("id") Integer id) {
        return transactionCommandService.trash(id);
    }

    @Mutation
    @Description("Restore a trashed transaction by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<TransactionResponseDeleteAt>> restoreTransaction(@Name("id") Integer id) {
        return transactionCommandService.restore(id);
    }

    @Mutation
    @Description("Permanently delete a transaction by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> deleteTransaction(@Name("id") Integer id) {
        return transactionCommandService.delete(id);
    }

    @Mutation
    @Description("Restore all trashed transactions")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> restoreAllTrashedTransactions() {
        return transactionCommandService.restoreAll();
    }

    @Mutation
    @Description("Permanently delete all trashed transactions")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> deleteAllTrashedTransactions() {
        return transactionCommandService.deleteAll();
    }
}
