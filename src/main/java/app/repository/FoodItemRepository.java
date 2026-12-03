package app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import app.entity.FoodItem;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
	public List<FoodItem> findByCategory(String category);
	public FoodItem findByFoodItemPk(Long foodItemPk);
}
