package ru.example;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class FoodRatings {

    private final Map<String, String> cuisineByFood = new HashMap<>();
    private final Map<String, Map<String, Integer>> ratingByFood = new HashMap<>();
    private final Map<String, TreeMap<Integer, TreeSet<String>>> foodByRating = new HashMap<>();

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        for (int i = 0; i < foods.length; i++) {
            cuisineByFood.put(foods[i], cuisines[i]);
            ratingByFood.computeIfAbsent(cuisines[i], (_) -> new HashMap<>());
            foodByRating.computeIfAbsent(cuisines[i], (_) -> new TreeMap<>((value1, value2) -> Integer.compare(value2, value1)));

            ratingByFood.get(cuisines[i]).put(foods[i], ratings[i]);

            foodByRating.get(cuisines[i]).putIfAbsent(ratings[i], new TreeSet<>());
            foodByRating.get(cuisines[i]).get(ratings[i]).add(foods[i]);
        }
    }

    public void changeRating(String food, int newRating) {
        String cuisine = cuisineByFood.get(food);
        int oldRating = ratingByFood.get(cuisine).get(food);
        ratingByFood.get(cuisine).put(food, newRating);

        TreeSet<String> set = foodByRating.get(cuisine).get(oldRating);
        set.remove(food);

        if (set.isEmpty()) {
            foodByRating.get(cuisine).remove(oldRating);
        }

        foodByRating.get(cuisine).putIfAbsent(newRating, new TreeSet<>());
        foodByRating.get(cuisine).get(newRating).add(food);
    }

    public String highestRated(String cuisine) {
        return foodByRating.get(cuisine).firstEntry().getValue().getFirst();
    }
}