package com.simple.controller;
import com.simple.model.Product;
import com.simple.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class HomeController {
    
    @Autowired
    private ProductService productService;
    
    @GetMapping("/")
    public String home(Model model, @RequestParam(required = false) String category) {
        List<Product> products;
        
        if (category != null && !category.isEmpty()) {
            products = productService.getProductsByCategory(category);
        } else {
            products = productService.getAllProducts();
        }
        
        model.addAttribute("products", products);
        model.addAttribute("categories", getCategories());
        return "index";
    }
    
    @GetMapping("/search")
    public String search(@RequestParam String query, Model model) {
        List<Product> products = productService.searchProducts(query);
        model.addAttribute("products", products);
        model.addAttribute("categories", getCategories());
        model.addAttribute("query", query);
        return "index";
    }

    private List<String> getCategories() {
        // In a real application, this would come from the database
        return List.of("Electronics", "Clothing", "Books", "Home & Garden", "Sports");
    }
}