package entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Category {

    private Long id;
    private String name;
    private String description;
    private Category parent;
    private List<Category> subCategoryList= new ArrayList<>();
    private List<Product> products = new ArrayList<>();

    public void addSubCategory(Category category){
        subCategoryList.add(category);
    }
    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product){
        products.remove(product);
    }

}
