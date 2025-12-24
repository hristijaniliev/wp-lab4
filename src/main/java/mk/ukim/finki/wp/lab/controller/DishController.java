package mk.ukim.finki.wp.lab.controller;

import jakarta.servlet.http.HttpSession;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.Rank;
import mk.ukim.finki.wp.lab.service.ChefService;
import mk.ukim.finki.wp.lab.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dishes")
public class DishController  {
    private final DishService dishService;
    private final ChefService chefService;
    
    public DishController(DishService dishService, ChefService chefService) {
        this.dishService = dishService;
        this.chefService = chefService;
    }
    
    @PostMapping
    public String postHandleDishes(HttpSession session, @RequestParam(required = false) Long chefId) {
        if(chefId == null) {
            return "redirect:/chefs?error=PleaseSelectChef";
        }
        session.setAttribute("chefId", chefId);
        return "redirect:/dishes";
    }
    
    @GetMapping
    public String getDishesPage(HttpSession session, @RequestParam(required = false) String error, Model model, @RequestParam(required = false) String nameFilter, @RequestParam(required = false) Integer preparationFilter, @RequestParam(required = false) Rank rankFilter, @RequestParam(required = false) String ratingFilter) {
        if(session.getAttribute("chefId") != null) {
            Long chefId = (Long) session.getAttribute("chefId");
            model.addAttribute("chef", chefService.findById(chefId));
        }
        
        // Ako ima nekoj od filtrite znaci ke filtrira ako se site prazni odime normal
        if(nameFilter != null || preparationFilter != null || rankFilter != null || ratingFilter != null) {
            Double rating = null;
            if(!ratingFilter.isEmpty()) {
                rating = Double.parseDouble(ratingFilter);
            }
            model.addAttribute("dishes", dishService.filterDishes(nameFilter, preparationFilter, rankFilter, rating));
        }
        else {
            model.addAttribute("dishes", dishService.listDishes());
        }
        
        model.addAttribute("ranks", Rank.values());
        return "dishesList";
    }
    
    @PostMapping("/add")
    public String saveDish(@RequestParam String dishId, @RequestParam String name, @RequestParam String cuisine, @RequestParam int preparationTime, @RequestParam Rank rank, @RequestParam double rating) {
        dishService.create(dishId, name, cuisine, preparationTime, rank, rating);
        return "redirect:/dishes";
    }
    
    @PostMapping("/edit/{id}")
    public String editDish(@PathVariable Long id, @RequestParam String dishId, @RequestParam String name, @RequestParam String cuisine, @RequestParam int preparationTime, @RequestParam Rank rank, @RequestParam double rating) {
        dishService.update(id, dishId, name, cuisine, preparationTime, rank, rating);
        return "redirect:/dishes";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteDish(@PathVariable Long id) {
        dishService.delete(id);
        return "redirect:/dishes";
    }
    
    @GetMapping("/dish-form/{id}")
    public String getEditDishForm(@PathVariable Long id, Model model) {
        Dish d = dishService.findById(id);
        if (d == null) {
            return "redirect:/dishes?error=DishNotFound.";
        }
        model.addAttribute("dish", d);
        model.addAttribute("ranks", Rank.values());
        return "dish-form";
    }
    
    @GetMapping("/dish-form")
    public String getAddDishPage(Model model) {
        model.addAttribute("ranks", Rank.values());
        return "dish-form";
    }
}
