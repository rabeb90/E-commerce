package main;

import main.entity.Category;
import main.entity.Product;
import main.service.CatalogueService;
import main.service.CategoryService;

import java.math.BigDecimal;

public class ECommerce {

    public static void main(String[] args) {
        CatalogueService catalogueService = new CatalogueService();
        CategoryService categoryService = new CategoryService();
        Product product= new Product(1L, "prod1", "", BigDecimal.valueOf(200), 2);
        Category category = new Category(1L, "catg1", "");
        Category categorySub = new Category(2L, "catg2", "");
        category.addProduct(product);
        category.addSubCategory(categorySub);
        Category categoryChild = new Category(2L, "catg2", "");
        catalogueService.addCategory(category, categoryChild);
        catalogueService.linkProduct(category, product);
        categoryService.addCategory(category);

    }

}
