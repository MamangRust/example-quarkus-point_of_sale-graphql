package com.example.graphql;

import java.util.List;

import org.eclipse.microprofile.graphql.Description;
import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Mutation;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.Query;

import com.example.domain.requests.product.CreateProductRequest;
import com.example.domain.requests.product.FindAllProductByCategoryRequest;
import com.example.domain.requests.product.FindAllProductByMerchantRequest;
import com.example.domain.requests.product.FindAllProductRequest;
import com.example.domain.requests.product.UpdateProductRequest;
import com.example.domain.response.api.ApiResponse;
import com.example.domain.response.api.ApiResponsePagination;
import com.example.domain.response.product.ProductResponse;
import com.example.domain.response.product.ProductResponseDeleteAt;
import com.example.service.product.ProductCommandService;
import com.example.service.product.ProductQueryService;

import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;

@GraphQLApi
public class ProductGraphQL {

    @Inject
    ProductQueryService productQueryService;

    @Inject
    ProductCommandService productCommandService;

    @Query
    @Description("Find all products paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponsePagination<List<ProductResponse>>> findAllProducts(
            @Name("request") FindAllProductRequest request) {
        return productQueryService.findAll(request);
    }

    @Query
    @Description("Find active products paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponsePagination<List<ProductResponseDeleteAt>>> findActiveProducts(
            @Name("request") FindAllProductRequest request) {
        return productQueryService.findActiveProducts(request);
    }

    @Query
    @Description("Find trashed products paginated")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<ApiResponsePagination<List<ProductResponseDeleteAt>>> findTrashedProducts(
            @Name("request") FindAllProductRequest request) {
        return productQueryService.findTrashedProducts(request);
    }

    @Query
    @Description("Find product by ID")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponse<ProductResponse>> findProductById(@Name("id") Long id) {
        return productQueryService.findById(id);
    }

    @Query
    @Description("Find products by merchant")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponsePagination<List<ProductResponse>>> findProductsByMerchant(
            @Name("request") FindAllProductByMerchantRequest request) {
        return productQueryService.findByMerchant(request);
    }

    @Query
    @Description("Find products by category name")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER" })
    public Uni<ApiResponsePagination<List<ProductResponse>>> findProductsByCategoryName(
            @Name("request") FindAllProductByCategoryRequest request) {
        return productQueryService.findByCategoryName(request);
    }

    @Mutation
    @Description("Create a new product with GraphQL-native Base64 image upload")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<ProductResponse>> createProduct(@Name("request") CreateProductRequest request) {
        return productCommandService.createProduct(request);
    }

    @Mutation
    @Description("Update an existing product with GraphQL-native Base64 image upload")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<ProductResponse>> updateProduct(@Name("id") Long id,
            @Name("request") UpdateProductRequest request) {
        request.setProductId(id.intValue());
        return productCommandService.updateProduct(request);
    }

    @Mutation
    @Description("Trash a product by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<ProductResponseDeleteAt>> trashProduct(@Name("id") Long id) {
        return productCommandService.trashedProduct(id.intValue());
    }

    @Mutation
    @Description("Restore a trashed product by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<ProductResponseDeleteAt>> restoreProduct(@Name("id") Long id) {
        return productCommandService.restoreProduct(id.intValue());
    }

    @Mutation
    @Description("Permanently delete a product by ID")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> deleteProductPermanent(@Name("id") Long id) {
        return productCommandService.deleteProductPermanent(id.intValue());
    }

    @Mutation
    @Description("Restore all trashed products")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> restoreAllProducts() {
        return productCommandService.restoreAllProducts();
    }

    @Mutation
    @Description("Permanently delete all trashed products")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<ApiResponse<Boolean>> deleteAllProductsPermanent() {
        return productCommandService.deleteAllProductsPermanent();
    }
}
