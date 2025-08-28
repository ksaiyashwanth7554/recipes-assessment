package in.sp.recipes.controller;


import in.sp.recipes.entity.Recipe;
import in.sp.recipes.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;


import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/recipes")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class RecipeController {
@Autowired private RecipeService service;


// GET /api/recipes?page=1&limit=10
@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public Map<String, Object> getAll(@RequestParam(defaultValue = "1") int page,
@RequestParam(defaultValue = "10") int limit) {
Page<Recipe> p = service.getAll(page, limit);
Map<String, Object> resp = new HashMap<>();
resp.put("page", page);
resp.put("limit", limit);
resp.put("total", p.getTotalElements());
resp.put("data", p.getContent());
return resp;
}


// GET /api/recipes/search?calories=<=400&title=pie&rating=>=4.5
@GetMapping(value = "/search", produces = MediaType.APPLICATION_JSON_VALUE)
public Map<String, Object> search(@RequestParam(required = false) String calories,
@RequestParam(required = false) String title,
@RequestParam(required = false) String cuisine,
@RequestParam(name = "total_time", required = false) String totalTime,
@RequestParam(required = false) String rating) {
List<Recipe> data = service.search(title, cuisine, calories, totalTime, rating);
Map<String, Object> resp = new HashMap<>();
resp.put("data", data);
return resp;
}
}