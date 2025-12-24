package mk.ukim.finki.wp.lab.service.specification;

import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.Rank;
import org.springframework.data.jpa.domain.Specification;

public class DishSpecification {
    public static Specification<Dish> filter(String name, Integer preparationTime, Rank rank, Double rating) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();
            
            if (name != null && !name.isEmpty()) {
                predicate = cb.and(predicate, cb.or(
                        cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"),
                        cb.like(cb.lower(root.get("cuisine")), "%" + name.toLowerCase() + "%")
                ));
            }
            
            if (preparationTime != null) {
                predicate = cb.and(predicate, cb.greaterThan(root.get("preparationTime"), preparationTime));
            }
            
            if (rank != null) {
                predicate = cb.and(predicate, cb.equal(root.get("rank"), rank));
            }
            
            if (rating != null) {
                predicate = cb.and(predicate, cb.greaterThan(root.get("rating"), rating));
            }
            
            return predicate;
        };
    }
}
