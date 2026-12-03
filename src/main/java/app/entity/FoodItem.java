package app.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;
import javax.validation.constraints.PositiveOrZero;
import javax.validation.constraints.Size;

@Entity
public class FoodItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long foodItemPk;
	
	@NotBlank(message = "name is required")
	@Size(max = 100, message = "name must be aT MOST 100 characters")
	@Column
	private String name;

	@Size(max = 255, message = "description must be AT MOST 255 characters")
	@Column
	private String description;

	@Positive(message = "price must be greater than 0")
	@Column
	private double price;

	// how many are still available (? ill be real this prob should not be for this app)
	@PositiveOrZero(message = "quantity must not be negative")
	@Column
	private int quantity;

	@NotBlank(message = "REQUIRED")
	@Size(max = 100, message = "category must be at most 100 characters")
	@Column
	private String category;

	// Constrc
	public FoodItem() {}

	public FoodItem(String name, String description, double price, int quantity, String category) {
		super();
		this.name = name;
		this.description = description;
		this.price = price;
		this.quantity = quantity;
		this.category = category;
	}

	public Long getFoodItemPk() {return foodItemPk;}
	public void setFoodItemPk(Long foodItemPk) {this.foodItemPk = foodItemPk;}
	
	public String getName() {return name;}
	public void setName(String name) {this.name = name;}
	
	public String getDescription() {return description;}
	public void setDescription(String description) {this.description = description;}
	
	public double getPrice() {return price;}
	public void setPrice(double price) {this.price = price;}
	
	public int getQuantity() {return quantity;}
	public void setQuantity(int quantity) {this.quantity = quantity;}
	
	public String getCategory() {return category;}
	public void setCategory(String category) {this.category = category;}

	//Might rework this later idk
	@Override
	public String toString() {
		return "FoodItem [foodItemPk=" + foodItemPk + ", name=" + name + ", description=" + description + ", price="
				+ price + ", quantity=" + quantity + ", category=" + category + "]";
	}
}
