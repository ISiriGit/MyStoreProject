package com.mystore.productservice.specification;

import org.springframework.data.jpa.domain.Specification;

import com.mystore.productservice.dto.ProductFilterRequest;
import com.mystore.productservice.model.Product;
import jakarta.persistence.criteria.Predicate;

import java.util.ArrayList;
import java.util.List;

public class ProductSpecifications {

    public static Specification<Product> filterBy(ProductFilterRequest filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Category
            if (filter.getCategories() != null && !filter.getCategories().isEmpty()) {
                System.out.println("Filtering by categories: " + filter.getCategories());
                predicates.add(root.get("category").in(filter.getCategories()));
            }

            // Brand
            if (filter.getBrands() != null && !filter.getBrands().isEmpty()) {
                predicates.add(root.get("brand").in(filter.getBrands()));
            }

            // Price
            Double min = filter.getPriceMin() != null ? filter.getPriceMin() : 0.0;
            Double max = filter.getPriceMax() != null ? filter.getPriceMax() : Double.MAX_VALUE;
            predicates.add(cb.between(root.get("price"), min, max));

            // Availability
            if (filter.getAvailability() != null && filter.getAvailability()) {
                predicates.add(cb.greaterThan(root.get("quantity"), 0));
            }

            // Search
            if (filter.getSearch() != null && !filter.getSearch().isBlank()) {
                String pattern = "%" + filter.getSearch().toLowerCase() + "%";
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("name")), pattern),
                        cb.like(cb.lower(root.get("description")), pattern)
                ));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
