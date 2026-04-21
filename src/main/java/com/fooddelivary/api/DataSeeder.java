package com.fooddelivary.api;

import com.fooddelivary.api.model.MenuItem;
import com.fooddelivary.api.model.Restaurant;
import com.fooddelivary.api.repository.MenuItemRepository;
import com.fooddelivary.api.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * DataSeeder - runs on application startup
 * Inserts 200 restaurants and 20 menu items each if no data exists
 */
@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only seed if no restaurants exist
        if (restaurantRepository.count() > 3) {
            System.out.println("Data already seeded. Skipping...");
            return;
        }

        System.out.println("Seeding 200 restaurants with 20 menu items each...");

        // Restaurant data - name, cuisine, area
        String[][] restaurantData = {
            {"Spice Route", "Indian", "Banjara Hills"},
            {"The Burger Lab", "American", "Jubilee Hills"},
            {"Pizza Planet", "Italian", "Madhapur"},
            {"Dragon Palace", "Chinese", "Gachibowli"},
            {"Sushi World", "Japanese", "Hitech City"},
            {"Taco Fiesta", "Mexican", "Kondapur"},
            {"Biryani House", "Indian", "Ameerpet"},
            {"The Pasta Place", "Italian", "Kukatpally"},
            {"Wok & Roll", "Chinese", "Dilsukhnagar"},
            {"Kebab Kingdom", "Indian", "Secunderabad"},
            {"Burger Barn", "American", "LB Nagar"},
            {"Noodle Nest", "Chinese", "Uppal"},
            {"The Pizza Hub", "Italian", "Miyapur"},
            {"Curry Corner", "Indian", "Mehdipatnam"},
            {"Thai Orchid", "Thai", "Banjara Hills"},
            {"Shawarma Street", "Arabic", "Tolichowki"},
            {"The Waffle House", "Desserts", "Jubilee Hills"},
            {"Grillmaster", "BBQ", "Madhapur"},
            {"Wrap & Roll", "Fast Food", "Gachibowli"},
            {"The Dosa Place", "South Indian", "Hitech City"},
            {"Chaat Chowk", "Indian Street Food", "Ameerpet"},
            {"Falafel House", "Arabic", "Banjara Hills"},
            {"The Steak House", "American", "Jubilee Hills"},
            {"Ramen Republic", "Japanese", "Madhapur"},
            {"Pho Vietnam", "Vietnamese", "Kondapur"},
            {"Mediterranean Bites", "Mediterranean", "Gachibowli"},
            {"The Sandwich Shop", "Fast Food", "Hitech City"},
            {"Andhra Spice", "Andhra", "Secunderabad"},
            {"Mumbai Street Food", "Street Food", "Kukatpally"},
            {"The Ice Cream Lab", "Desserts", "Banjara Hills"},
            {"Healthy Bites", "Healthy", "Jubilee Hills"},
            {"The Idli House", "South Indian", "Madhapur"},
            {"Dum Pukht", "Mughlai", "Gachibowli"},
            {"Coastal Flavors", "Seafood", "Hitech City"},
            {"The Paratha Place", "North Indian", "Kondapur"},
            {"Hakka Noodles", "Chinese", "Ameerpet"},
            {"The Croissant Cafe", "Bakery", "Banjara Hills"},
            {"South Spice", "South Indian", "Jubilee Hills"},
            {"The BBQ Nation", "BBQ", "Madhapur"},
            {"Momo Junction", "Tibetan", "Gachibowli"},
            {"The Rolls Hub", "Fast Food", "Hitech City"},
            {"Nawabs Kitchen", "Mughlai", "Secunderabad"},
            {"The Smoothie Bar", "Healthy", "Kukatpally"},
            {"Paneer Palace", "North Indian", "Dilsukhnagar"},
            {"The Chicken Shop", "Fast Food", "LB Nagar"},
            {"Punjabi Tadka", "North Indian", "Uppal"},
            {"The Cake Shop", "Bakery", "Miyapur"},
            {"Konkan Kitchen", "Coastal", "Mehdipatnam"},
            {"The Dhaba", "North Indian", "Tolichowki"},
            {"Maggi Point", "Fast Food", "Banjara Hills"},
            {"The Fish Market", "Seafood", "Jubilee Hills"},
            {"Veg Delight", "Vegetarian", "Madhapur"},
            {"The Momos Place", "Tibetan", "Gachibowli"},
            {"Biryani Brothers", "Indian", "Hitech City"},
            {"The Juice Bar", "Healthy", "Kondapur"},
            {"Al Baik", "Arabic", "Ameerpet"},
            {"The Pancake House", "Breakfast", "Banjara Hills"},
            {"Chettinad Kitchen", "South Indian", "Jubilee Hills"},
            {"The Pita Place", "Mediterranean", "Madhapur"},
            {"Hot & Sour", "Chinese", "Gachibowli"},
            {"The Kathi Roll", "Fast Food", "Hitech City"},
            {"Royal Biryani", "Indian", "Secunderabad"},
            {"The Coffee House", "Cafe", "Kukatpally"},
            {"Malabar Kitchen", "Kerala", "Dilsukhnagar"},
            {"The Wrap Factory", "Fast Food", "LB Nagar"},
            {"Hyderabadi Dawat", "Hyderabadi", "Uppal"},
            {"The Waffle Corner", "Desserts", "Miyapur"},
            {"Tandoor Express", "Indian", "Mehdipatnam"},
            {"The Naan Place", "North Indian", "Tolichowki"},
            {"Crispy Chicken", "Fast Food", "Banjara Hills"},
            {"The Dal Makhani House", "North Indian", "Jubilee Hills"},
            {"Sichuan Kitchen", "Chinese", "Madhapur"},
            {"The Pav Bhaji Stall", "Street Food", "Gachibowli"},
            {"Kerala Express", "Kerala", "Hitech City"},
            {"The Shawarma Hub", "Arabic", "Kondapur"},
            {"Burger Junction", "American", "Ameerpet"},
            {"The Raita House", "Indian", "Banjara Hills"},
            {"Masala Magic", "Indian", "Jubilee Hills"},
            {"The Fritter Shop", "Fast Food", "Madhapur"},
            {"Dim Sum Garden", "Chinese", "Gachibowli"},
            {"The Samosa King", "Street Food", "Hitech City"},
            {"Lucknow Biryani", "Mughlai", "Secunderabad"},
            {"The Crepe Station", "French", "Kukatpally"},
            {"Tandoori Nights", "Indian", "Dilsukhnagar"},
            {"The Spring Roll House", "Chinese", "LB Nagar"},
            {"Goa Beach Shack", "Coastal", "Uppal"},
            {"The Hummus House", "Mediterranean", "Miyapur"},
            {"Andhra Kitchen", "Andhra", "Mehdipatnam"},
            {"The Brownie Point", "Desserts", "Tolichowki"},
            {"Kolkata Rolls", "Bengali", "Banjara Hills"},
            {"The Fried Rice Hub", "Chinese", "Jubilee Hills"},
            {"Rajasthani Thali", "Rajasthani", "Madhapur"},
            {"The Vada Pav Corner", "Street Food", "Gachibowli"},
            {"North Indian Bites", "North Indian", "Hitech City"},
            {"The Lemon Rice Place", "South Indian", "Kondapur"},
            {"Spicy Wings", "American", "Ameerpet"},
            {"The Kulfi Corner", "Desserts", "Banjara Hills"},
            {"Maharashtrian Kitchen", "Maharashtrian", "Jubilee Hills"},
            {"The Falafel Stand", "Arabic", "Madhapur"},
            {"Chicken 65 House", "South Indian", "Gachibowli"},
            {"The Pani Puri Stall", "Street Food", "Hitech City"},
            {"Kashmiri Kitchen", "Kashmiri", "Secunderabad"},
            {"The Lassi Bar", "Beverages", "Kukatpally"},
            {"Mangalorean Bites", "Coastal", "Dilsukhnagar"},
            {"The Omelette House", "Breakfast", "LB Nagar"},
            {"Hyderabadi Haleem", "Hyderabadi", "Uppal"},
            {"The Cake Factory", "Bakery", "Miyapur"},
            {"Tamil Kitchen", "Tamil", "Mehdipatnam"},
            {"The Bhel Corner", "Street Food", "Tolichowki"},
            {"Pizza Express", "Italian", "Banjara Hills"},
            {"The Curd Rice Place", "South Indian", "Jubilee Hills"},
            {"Afghani Cuisine", "Afghani", "Madhapur"},
            {"The Corn Stall", "Street Food", "Gachibowli"},
            {"Awadhi Kitchen", "Mughlai", "Hitech City"},
            {"The Mango Shake Bar", "Beverages", "Kondapur"},
            {"Gongura Kitchen", "Andhra", "Ameerpet"},
            {"The Dhokla House", "Gujarati", "Banjara Hills"},
            {"Bengali Sweets", "Bengali", "Jubilee Hills"},
            {"The Litti Chokha Place", "Bihari", "Madhapur"},
            {"Coorg Kitchen", "Karnataka", "Gachibowli"},
            {"The Dahi Puri Stall", "Street Food", "Hitech City"},
            {"Sindhi Kitchen", "Sindhi", "Secunderabad"},
            {"The Fry Up House", "American", "Kukatpally"},
            {"Parsi Dhaba", "Parsi", "Dilsukhnagar"},
            {"The Noodle Bar", "Asian Fusion", "LB Nagar"},
            {"Odisha Kitchen", "Odia", "Uppal"},
            {"The Butter Chicken Place", "North Indian", "Miyapur"},
            {"Mizo Kitchen", "Northeast Indian", "Mehdipatnam"},
            {"The Pork Ribs House", "BBQ", "Tolichowki"},
            {"Konkani Kitchen", "Coastal", "Banjara Hills"},
            {"The Aloo Tikki Stall", "Street Food", "Jubilee Hills"},
            {"Udupi Kitchen", "South Indian", "Madhapur"},
            {"The Churros Corner", "Desserts", "Gachibowli"},
            {"Kashmiri Wazwan", "Kashmiri", "Hitech City"},
            {"The Milkshake Bar", "Beverages", "Kondapur"},
            {"Garhwali Kitchen", "North Indian", "Ameerpet"},
            {"The Egg Factory", "Fast Food", "Banjara Hills"},
            {"Manipuri Kitchen", "Northeast Indian", "Jubilee Hills"},
            {"The Jalebi House", "Sweets", "Madhapur"},
            {"Kodava Kitchen", "Karnataka", "Gachibowli"},
            {"The Chaat Corner", "Street Food", "Hitech City"},
            {"Kumaoni Kitchen", "North Indian", "Secunderabad"},
            {"The Puff Pastry Place", "Bakery", "Kukatpally"},
            {"Marwari Kitchen", "Rajasthani", "Dilsukhnagar"},
            {"The Smoothie Station", "Healthy", "LB Nagar"},
            {"Tripuri Kitchen", "Northeast Indian", "Uppal"},
            {"The Idiyappam Place", "Kerala", "Miyapur"},
            {"Bihari Kitchen", "Bihari", "Mehdipatnam"},
            {"The Gulab Jamun House", "Sweets", "Tolichowki"},
            {"Naga Kitchen", "Northeast Indian", "Banjara Hills"},
            {"The Poha House", "Breakfast", "Jubilee Hills"},
            {"Assamese Kitchen", "Northeast Indian", "Madhapur"},
            {"The Sambar House", "South Indian", "Gachibowli"},
            {"Dogri Kitchen", "North Indian", "Hitech City"},
            {"The Hot Dog Stand", "American", "Kondapur"},
            {"Malyali Kitchen", "Kerala", "Ameerpet"},
            {"The Rasgulla House", "Sweets", "Banjara Hills"},
            {"Himachali Kitchen", "North Indian", "Jubilee Hills"},
            {"The Appam Place", "Kerala", "Madhapur"},
            {"Bodo Kitchen", "Northeast Indian", "Gachibowli"},
            {"The Kheer Corner", "Sweets", "Hitech City"},
            {"Punjabi Haveli", "North Indian", "Secunderabad"},
            {"The Egg Roll Place", "Fast Food", "Kukatpally"},
            {"Kannada Kitchen", "Karnataka", "Dilsukhnagar"},
            {"The Mishti Doi Place", "Bengali", "LB Nagar"},
            {"Telangana Thali", "Telangana", "Uppal"},
            {"The Tandoor House", "Indian", "Miyapur"},
            {"Haryanvi Kitchen", "North Indian", "Mehdipatnam"},
            {"The Chivda Corner", "Snacks", "Tolichowki"},
            {"UP Kitchen", "North Indian", "Banjara Hills"},
            {"The Lasagna Place", "Italian", "Jubilee Hills"},
            {"Gujju Kitchen", "Gujarati", "Madhapur"},
            {"The Murukku House", "South Indian", "Gachibowli"},
            {"Bhojpuri Kitchen", "Bihari", "Hitech City"},
            {"The Fruit Bowl", "Healthy", "Kondapur"},
            {"Tamilian Kitchen", "Tamil", "Ameerpet"},
            {"The Kebab Corner", "Indian", "Banjara Hills"},
            {"Kongu Kitchen", "Tamil", "Jubilee Hills"},
            {"The Doughnut Shop", "Bakery", "Madhapur"},
            {"Bundelkhandi Kitchen", "North Indian", "Gachibowli"},
        };

        // Menu items per cuisine type
        String[][][] menuData = {
            // Indian
            {{"Butter Chicken", "Creamy tomato-based chicken curry", "280", "Main Course"},
             {"Dal Makhani", "Slow-cooked black lentils", "220", "Main Course"},
             {"Paneer Tikka", "Grilled cottage cheese with spices", "260", "Starters"},
             {"Garlic Naan", "Soft bread with garlic butter", "60", "Breads"},
             {"Chicken Biryani", "Fragrant rice with spiced chicken", "320", "Rice"},
             {"Palak Paneer", "Cottage cheese in spinach gravy", "240", "Main Course"},
             {"Samosa", "Crispy pastry with spiced filling", "40", "Snacks"},
             {"Mango Lassi", "Chilled mango yogurt drink", "80", "Drinks"},
             {"Aloo Gobi", "Potato and cauliflower curry", "200", "Main Course"},
             {"Tandoori Chicken", "Clay oven roasted chicken", "340", "Starters"},
             {"Raita", "Yogurt with vegetables", "60", "Sides"},
             {"Gulab Jamun", "Sweet milk dumplings in syrup", "80", "Desserts"},
             {"Rogan Josh", "Slow cooked lamb curry", "360", "Main Course"},
             {"Jeera Rice", "Cumin flavored rice", "120", "Rice"},
             {"Onion Bhaji", "Crispy onion fritters", "100", "Snacks"},
             {"Chicken Tikka Masala", "Grilled chicken in creamy sauce", "300", "Main Course"},
             {"Chapati", "Whole wheat flatbread", "30", "Breads"},
             {"Kheer", "Rice pudding with cardamom", "90", "Desserts"},
             {"Fish Curry", "Coastal style fish in coconut gravy", "320", "Main Course"},
             {"Masala Chai", "Spiced Indian tea", "40", "Drinks"}},
            // American
            {{"Classic Burger", "Beef patty with lettuce and cheese", "250", "Burgers"},
             {"Cheese Fries", "Crispy fries with melted cheese", "150", "Sides"},
             {"BBQ Chicken Wings", "Smoky grilled chicken wings", "280", "Starters"},
             {"Club Sandwich", "Triple decker sandwich", "220", "Sandwiches"},
             {"Onion Rings", "Crispy battered onion rings", "120", "Sides"},
             {"Chocolate Milkshake", "Thick creamy chocolate shake", "160", "Drinks"},
             {"Caesar Salad", "Romaine lettuce with caesar dressing", "200", "Salads"},
             {"Double Patty Burger", "Two beef patties with all toppings", "350", "Burgers"},
             {"Loaded Nachos", "Tortilla chips with toppings", "200", "Snacks"},
             {"Mac and Cheese", "Creamy macaroni and cheese", "220", "Mains"},
             {"Pulled Pork Sandwich", "Slow cooked pork with BBQ sauce", "280", "Sandwiches"},
             {"Strawberry Milkshake", "Fresh strawberry milkshake", "150", "Drinks"},
             {"Hot Dog", "Classic American hot dog", "180", "Snacks"},
             {"Coleslaw", "Creamy cabbage salad", "80", "Sides"},
             {"Chicken Burger", "Crispy fried chicken burger", "240", "Burgers"},
             {"Sweet Potato Fries", "Crispy sweet potato fries", "150", "Sides"},
             {"Brownie Sundae", "Warm brownie with ice cream", "180", "Desserts"},
             {"Lemonade", "Fresh squeezed lemonade", "80", "Drinks"},
             {"Fish and Chips", "Battered fish with chips", "280", "Mains"},
             {"Apple Pie", "Classic American apple pie", "150", "Desserts"}},
            // Italian
            {{"Margherita Pizza", "Classic tomato and mozzarella", "280", "Pizza"},
             {"Pepperoni Pizza", "Spicy pepperoni with cheese", "320", "Pizza"},
             {"Spaghetti Bolognese", "Pasta with meat sauce", "260", "Pasta"},
             {"Penne Arrabbiata", "Penne with spicy tomato sauce", "220", "Pasta"},
             {"Tiramisu", "Classic Italian dessert", "180", "Desserts"},
             {"Garlic Bread", "Toasted bread with garlic butter", "80", "Sides"},
             {"Bruschetta", "Toasted bread with tomatoes", "120", "Starters"},
             {"Risotto", "Creamy Italian rice dish", "280", "Mains"},
             {"Lasagna", "Layered pasta with meat and cheese", "300", "Mains"},
             {"Panna Cotta", "Creamy Italian dessert", "150", "Desserts"},
             {"Caesar Salad", "Classic salad with caesar dressing", "180", "Salads"},
             {"Chicken Parmesan", "Breaded chicken with tomato sauce", "320", "Mains"},
             {"Caprese Salad", "Tomato, mozzarella and basil", "160", "Salads"},
             {"Fettuccine Alfredo", "Pasta in creamy white sauce", "280", "Pasta"},
             {"Minestrone Soup", "Classic Italian vegetable soup", "140", "Soups"},
             {"Four Cheese Pizza", "Four varieties of cheese pizza", "360", "Pizza"},
             {"Gelato", "Italian ice cream", "120", "Desserts"},
             {"Focaccia", "Italian flat bread with herbs", "100", "Breads"},
             {"Gnocchi", "Potato dumplings with sauce", "240", "Mains"},
             {"Espresso", "Strong Italian coffee", "60", "Drinks"}},
            // Chinese
            {{"Fried Rice", "Wok fried rice with vegetables", "180", "Rice"},
             {"Hakka Noodles", "Stir fried noodles", "180", "Noodles"},
             {"Manchurian", "Crispy balls in spicy sauce", "200", "Starters"},
             {"Spring Rolls", "Crispy vegetable rolls", "140", "Starters"},
             {"Sweet and Sour Chicken", "Chicken in tangy sauce", "260", "Mains"},
             {"Dim Sum", "Steamed dumplings variety", "220", "Starters"},
             {"Hot and Sour Soup", "Tangy spicy soup", "120", "Soups"},
             {"Chilli Chicken", "Crispy chicken in chilli sauce", "260", "Starters"},
             {"Wonton Soup", "Dumplings in clear broth", "140", "Soups"},
             {"Kung Pao Chicken", "Spicy chicken with peanuts", "280", "Mains"},
             {"Sesame Chicken", "Crispy chicken with sesame sauce", "280", "Mains"},
             {"Egg Fried Rice", "Rice with scrambled eggs", "180", "Rice"},
             {"Chicken Lollipop", "Marinated chicken wings", "240", "Starters"},
             {"Vegetable Fried Rice", "Wok fried rice with vegetables", "160", "Rice"},
             {"Peking Duck", "Crispy roasted duck", "480", "Mains"},
             {"Mapo Tofu", "Spicy tofu in chilli bean sauce", "200", "Mains"},
             {"Bok Choy Stir Fry", "Stir fried Chinese cabbage", "160", "Sides"},
             {"Fortune Cookies", "Crispy cookies with messages", "80", "Desserts"},
             {"Jasmine Tea", "Fragrant Chinese tea", "60", "Drinks"},
             {"Lychee Dessert", "Fresh lychee with syrup", "120", "Desserts"}},
        };

        List<Restaurant> restaurants = new ArrayList<>();
        int menuTypeCount = menuData.length;

        for (int i = 0; i < restaurantData.length; i++) {
            Restaurant r = new Restaurant();
            r.setName(restaurantData[i][0]);
            r.setCuisine(restaurantData[i][1]);
            r.setAddress(restaurantData[i][2] + ", Hyderabad");
            r.setDeliveryTime(20 + (i % 5) * 10);
            r.setMinOrder(100.0 + (i % 10) * 50);
            r.setRating(3.5 + (i % 5) * 0.3);
            r.setIsOpen(true);
            restaurants.add(r);
        }

        // Save all restaurants
        List<Restaurant> savedRestaurants = restaurantRepository.saveAll(restaurants);
        System.out.println("Saved " + savedRestaurants.size() + " restaurants");

        // Add 20 menu items to each restaurant
        List<MenuItem> allMenuItems = new ArrayList<>();
        for (int i = 0; i < savedRestaurants.size(); i++) {
            Restaurant restaurant = savedRestaurants.get(i);
            String[][] menu = menuData[i % menuTypeCount];

            for (String[] itemData : menu) {
                MenuItem item = new MenuItem();
                item.setName(itemData[0]);
                item.setDescription(itemData[1]);
                item.setPrice(Double.parseDouble(itemData[2]));
                item.setCategory(itemData[3]);
                item.setIsAvailable(true);
                item.setRestaurant(restaurant);
                allMenuItems.add(item);
            }
        }

        menuItemRepository.saveAll(allMenuItems);
        System.out.println("Saved " + allMenuItems.size() + " menu items");
        System.out.println("Data seeding complete!");
    }
}
