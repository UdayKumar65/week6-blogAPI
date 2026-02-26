package service;

import java.util.List;

import entity.Category;

public interface CategoryService {

    Category createCategory(Category category);

    List<java.util.Locale.Category> getAllCategories();

    java.util.Locale.Category getCategoryById(Long id);

    Category updateCategory(Long id, Category category);

    void deleteCategory(Long id);

	Category createCategory1(Category category);

	Category createCategory11(Category category);
}