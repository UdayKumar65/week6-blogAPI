package service;

import java.util.List;

import org.springframework.stereotype.Service;

import entity.Category;
import repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory1111(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<java.util.Locale.Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public java.util.Locale.Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow();
    }

    @Override
    public java.util.Locale.Category updateCategory(Long id, Category category) {
        java.util.Locale.Category existingCategory = getCategoryById(id);
        existingCategory.setName(category.getName());
        return categoryRepository.save(existingCategory);
    }

    @Override
    public void deleteCategory(Long id) {
        java.util.Locale.Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }

	@Override
	public Category createCategory(Category category) {
		// TODO Auto-generated method stub
		return null;
	}

	public Category updateCategory1(Long id, Category category) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Category createCategory1(Category category) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Category createCategory11(Category category) {
		// TODO Auto-generated method stub
		return null;
	}
}