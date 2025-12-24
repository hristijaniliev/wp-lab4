package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.Rank;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import mk.ukim.finki.wp.lab.service.specification.DishSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishServiceImpl implements DishService {
    
    private final DishRepository dishRepository;
    
    public DishServiceImpl(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }
    
    @Override
    public List<Dish> listDishes() {
        return dishRepository.findAll();
    }
    
    @Override
    public List<Dish> filterDishes(String name, Integer preparationTime, Rank rank, Double rating) {
        return dishRepository.findAll(DishSpecification.filter(name, preparationTime, rank, rating));
    }
    
    @Override
    public Dish findByDishId(String dishId) {
        return dishRepository.findByDishId(dishId);
    }

    @Override
    public Dish findById(Long id) {
        return dishRepository.findById(id).orElse(null);
    }


    @Override
    public Dish create(String dishId, String name, String cuisine, int preparationTime, Rank rank, double rating) {
        Dish d = new Dish(dishId, name, cuisine, preparationTime, rank, rating);
        dishRepository.save(d);
        return d;
    }
    
    @Override
    public Dish update(Long id, String dishId, String name, String cuisine, int preparationTime, Rank rank, double rating) {
        Dish d = dishRepository.findById(id).orElse(null);
        if(d == null) {
            return null;
        }
        d.setCuisine(cuisine);
        d.setPreparationTime(preparationTime);
        d.setName(name);
        d.setDishId(dishId);
        d.setRank(rank);
        d.setRating(rating);
        dishRepository.save(d);
        return d;
    }
    
    @Override
    public List<Dish> findAllByChef(Long chefId) {
        return dishRepository.findAllByChef_Id(chefId);
    }
    
    @Override
    public void delete(Long id) {
        dishRepository.deleteById(id);
    }
}
