package app.components;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.FoodItem;
import app.repository.FoodItemRepository;

@Component
public class MenuManager {

	@Autowired
	FoodItemRepository fr;

	//  basic funcs
	public List<FoodItem> getAllFoodItems() {return fr.findAll();}
	public List<FoodItem> findByCategory(String category) {return fr.findByCategory(category);}
	
	public FoodItem getFoodItem(Long foodItemPk) {return fr.findByFoodItemPk(foodItemPk);}
	public FoodItem addFoodItems(FoodItem foodItem) {return fr.save(foodItem);}

	// checks if there is more quanity to meet the demand, reutrns false if not enough and true if it is.
	public Boolean updateQuantity(Long foodItemPk, int quantity) {
		FoodItem item = fr.findByFoodItemPk(foodItemPk);
		if (item == null || quantity <= 0 || item.getQuantity() < quantity) {
			return false;
		}
		item.setQuantity(item.getQuantity() - quantity);
		fr.save(item);
		return true;
	}
}
