package app.components;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import app.entity.FoodItem;
import app.repository.FoodItemRepository;
@Component
@ConditionalOnProperty(name = "app.load-test-data", havingValue = "true")
public class AdminComponent implements CommandLineRunner {

	@Autowired
	FoodItemRepository fr;

	public void InitializeFoodMenu() {
		if (fr.count() > 0) {
			return;
		}
		
		// TEMPLATE DO NOT DELETE YET UNTIL FINAL FINAL (copy and double click ig)
		//fr.save(new FoodItem("FoodName", "FoodDescc", price, quantity, categ)); 
		fr.save(new FoodItem("Chicken Adobo", "Chicken adobo with garlic rice", 85.0, 50, "Meals"));
		fr.save(new FoodItem("Iced Tea", "Tall glass of iced tesa", 40.0, 100, "Drinks"));
		fr.save(new FoodItem("Beef Burger", "Quarter-pound burger with fries", 60.0, 30, "Snacks"));
		fr.save(new FoodItem("Pork Sinigang", "Pork sniigang with rice", 90.0, 40, "Meals"));
		fr.save(new FoodItem("Bottled Water", "500ml purified water", 20.0, 200, "Drinks"));
		fr.save(new FoodItem("French Fries", "Large fries", 45.0, 60, "Snacks"));
		System.out.println("Starter menu loaded.");
	}

	@Override
	public void run(String... args) throws Exception {
		InitializeFoodMenu();
	}
}
