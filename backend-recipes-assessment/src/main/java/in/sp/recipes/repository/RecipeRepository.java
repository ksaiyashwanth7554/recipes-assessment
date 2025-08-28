package in.sp.recipes.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import in.sp.recipes.entity.*;


@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long>, JpaSpecificationExecutor<Recipe> { }
