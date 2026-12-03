package app.rest.controllers;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.ConstraintViolation;
import javax.validation.Validator;

import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.components.MenuManager;
import app.entity.FoodItem;
import app.rest.errorhandlers.ServiceException;

@Component
@Path("/menu")
public class MenuController {

	// DON"T QUICK FIX FOR NOW IT WORKS
	@Autowired 
	private MenuManager mm;

	@Autowired
	private Validator validator;
	
	
	// sorterss

	// http://localhost:8080/menu/all
	@GET
	@Path("/all")
	@Produces(MediaType.APPLICATION_JSON)
	public List<FoodItem> getAllFoodItems() {
		List<FoodItem> items = mm.getAllFoodItems();
		if (items.isEmpty()) {
			throw ServiceException.notFound("No food items found.");
		}
		return items;
	}

	// http://localhost:8080/menu/category?category=Drinks
	@GET
	@Path("/category")
	@Produces(MediaType.APPLICATION_JSON)
	public List<FoodItem> getFoodItems(@QueryParam("category") String category) {
		if (category == null || category.trim().isEmpty()) {
			throw ServiceException.badRequest("category is required");
		}
		List<FoodItem> items = mm.findByCategory(category);
		if (items.isEmpty()) {
			throw ServiceException.notFound("No food items found for this category.");
		}
		return items;
	}

	// http://localhost:8080/menu/add   (form params)
	@POST
	@Path("/add")
	@Produces(MediaType.APPLICATION_JSON)
	public FoodItem addFoodItems(
			@FormParam("name") String name,
			@FormParam("description") String description,
			@FormParam("price") Double price,
			@FormParam("quantityAvailable") Integer quantityAvailable,
			@FormParam("category") String category) {
		if (price == null) {
			throw ServiceException.badRequest("price is required");
		}
		if (quantityAvailable == null) {
			throw ServiceException.badRequest("quantityAvailable is required");
		}
		FoodItem item = new FoodItem(name, description, price, quantityAvailable, category);
		Set<ConstraintViolation<FoodItem>> violations = validator.validate(item);
		if (!violations.isEmpty()) {
			String message = violations.stream()
					.map(ConstraintViolation::getMessage)
					.sorted()
					.collect(Collectors.joining("; "));
			throw ServiceException.badRequest(message);
		}
		return mm.addFoodItems(item);
	}

	// http://localhost:8080/menu/getFoodItem?foodItemPk=1
	@GET
	@Path("/getFoodItem")
	@Produces(MediaType.APPLICATION_JSON)
	public FoodItem getFoodItem(@QueryParam("foodItemPk") Long foodItemPk) {
		if (foodItemPk == null || foodItemPk <= 0) {
			throw ServiceException.badRequest("foodItemPk is required and must be a positive number");
		}
		FoodItem item = mm.getFoodItem(foodItemPk);
		if (item == null) {
			throw ServiceException.notFound("Food item not found");
		}
		return item;
	}

	// http://localhost:8080/menu/updateQuantity   (form params) -> true/false oNLY
	@POST
	@Path("/updateQuantity")
	@Produces(MediaType.APPLICATION_JSON)
	public Boolean updateQuantity(
			@FormParam("foodItemPk") Long foodItemPk,
			@FormParam("quantity") Integer quantity) {
		if (foodItemPk == null || foodItemPk <= 0) {
			throw ServiceException.badRequest("foodItemPk is required and must be a positive number");
		}
		if (quantity == null || quantity <= 0) {
			throw ServiceException.badRequest("quantity is required and must be greater than 0");
		}
		return mm.updateQuantity(foodItemPk, quantity);
	}
}
