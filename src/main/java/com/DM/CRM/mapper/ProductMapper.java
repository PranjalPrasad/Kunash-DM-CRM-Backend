package com.DM.CRM.mapper;
import com.DM.CRM.dto.responseDto.CategoryResponse;
import com.DM.CRM.dto.responseDto.ProductPriceHistoryResponse;
import com.DM.CRM.dto.responseDto.ProductResponse;
import com.DM.CRM.entity.Category;
import com.DM.CRM.entity.Product;
import com.DM.CRM.entity.ProductPriceHistory;
import com.DM.CRM.entity.User;
import com.DM.CRM.repository.CategoryRepository;
import com.DM.CRM.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Entity to response, written by hand, for categories, products and price history.
 */
@Component
public class ProductMapper {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public ProductMapper(CategoryRepository categoryRepository, UserRepository userRepository) {
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    // ---------------- category

    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getClientId(), category.getParentId(),
                category.getName(), category.getStatus());
    }

    public List<CategoryResponse> toCategoryResponses(List<Category> categories) {
        return categories.stream().map(this::toResponse).toList();
    }

    // ---------------- product

    public ProductResponse toResponse(Product product) {
        String categoryName = null;
        if (product.getCategoryId() != null) {
            categoryName = categoryRepository.findById(product.getCategoryId()).map(Category::getName).orElse(null);
        }
        return build(product, categoryName);
    }

    /** One query for all category names instead of one per product. */
    public List<ProductResponse> toProductResponses(List<Product> products) {
        Set<Long> categoryIds = new HashSet<>();
        for (Product product : products) {
            if (product.getCategoryId() != null) {
                categoryIds.add(product.getCategoryId());
            }
        }
        Map<Long, String> names = new HashMap<>();
        if (!categoryIds.isEmpty()) {
            for (Category category : categoryRepository.findByIdIn(categoryIds)) {
                names.put(category.getId(), category.getName());
            }
        }
        return products.stream().map(p -> build(p, names.get(p.getCategoryId()))).toList();
    }

    // ---------------- price history

    /** One query for all user names instead of one per row. */
    public List<ProductPriceHistoryResponse> toHistoryResponses(List<ProductPriceHistory> rows) {
        Set<Long> userIds = new HashSet<>();
        for (ProductPriceHistory row : rows) {
            if (row.getCreatedBy() != null) {
                userIds.add(row.getCreatedBy());
            }
        }
        Map<Long, String> names = new HashMap<>();
        if (!userIds.isEmpty()) {
            for (User user : userRepository.findAllById(userIds)) {
                names.put(user.getId(), user.getFullName());
            }
        }
        return rows.stream().map(row -> new ProductPriceHistoryResponse(
                row.getId(),
                row.getProductId(),
                row.getOldRegularPrice(),
                row.getOldOfferPrice(),
                row.getNewRegularPrice(),
                row.getNewOfferPrice(),
                row.getReason(),
                row.getCreatedBy(),
                row.getCreatedBy() == null ? "System" : names.getOrDefault(row.getCreatedBy(), "Unknown"),
                row.getCreatedAt())).toList();
    }

    private ProductResponse build(Product product, String categoryName) {
        BigDecimal effective = product.getOfferPrice() != null ? product.getOfferPrice() : product.getRegularPrice();
        return new ProductResponse(
                product.getId(),
                product.getClientId(),
                product.getCategoryId(),
                categoryName,
                product.getName(),
                product.getType(),
                product.getType().getLabel(),
                product.getUnit(),
                product.getDescription(),
                product.getRegularPrice(),
                product.getOfferPrice(),
                effective,
                product.getStatus(),
                product.getStatus().getLabel(),
                product.getCreatedAt(),
                product.getUpdatedAt());
    }
}
