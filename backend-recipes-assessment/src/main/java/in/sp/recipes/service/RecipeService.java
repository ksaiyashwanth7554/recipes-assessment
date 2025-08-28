package in.sp.recipes.service;


import in.sp.recipes.entity.Recipe;
import in.sp.recipes.repository.RecipeRepository;
import in.sp.recipes.spec.RecipeSpecifications;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class RecipeService {
@Autowired private RecipeRepository repo;


public Page<Recipe> getAll(int page, int limit) {
Pageable pageable = PageRequest.of(page-1, limit, Sort.by(Sort.Direction.DESC, "rating"));
return repo.findAll(pageable);
}


public List<Recipe> search(String title, String cuisine, String calories, String totalTime, String rating) {
Specification<Recipe> spec = Specification.where(RecipeSpecifications.titleContains(title))
.and(RecipeSpecifications.cuisineEquals(cuisine))
.and(RecipeSpecifications.caloriesOp(calories))
.and(RecipeSpecifications.totalTimeOp(totalTime))
.and(RecipeSpecifications.ratingOp(rating));
return repo.findAll(spec, Sort.by(Sort.Direction.DESC, "rating"));
}
}