package repository;

import java.util.Locale.Category;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

	entity.Category saveAll(entity.Category category);

	entity.Category save(entity.Category category);}