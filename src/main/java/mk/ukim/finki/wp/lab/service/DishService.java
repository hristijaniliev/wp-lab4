package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.Rank;

import java.util.List;

public interface DishService {
    List<Dish> listDishes();
    List<Dish> filterDishes(String name, Integer preparationTime, Rank rank, Double rating);
    Dish findByDishId(String dishId);
    Dish findById(Long id);
    Dish create(String dishId, String name, String cuisine, int preparationTime, Rank rank, double rating);
    Dish update(Long id, String dishId, String name, String cuisine, int preparationTime, Rank rank, double rating);
    List<Dish> findAllByChef(Long chefId);
    void delete(Long id);
}
