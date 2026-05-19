package com.ecommerce.controller;

import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping({"/", "/products"})
    public String listProducts(
            @RequestParam(required = false) String q,
            @RequestParam(required = false, defaultValue = "all") String category,
            Model model) {

        List<Product> products = (q != null && !q.isBlank()) || !"all".equalsIgnoreCase(category)
                ? productService.searchProducts(q, category)
                : productService.getAllProducts();

        model.addAttribute("products", products);
        model.addAttribute("categories", productService.getCategories());
        model.addAttribute("searchQuery", q != null ? q : "");
        model.addAttribute("selectedCategory", category);
        model.addAttribute("pageTitle", "Shop");
        return "products";
    }

    @GetMapping("/products/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id)
                .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND, "Product not found"));
        model.addAttribute("product", product);
        model.addAttribute("pageTitle", product.getName());
        return "product-detail";
    }
}
