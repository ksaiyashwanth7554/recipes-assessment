package in.sp.recipes.util;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.sp.recipes.entity.Recipe;
import in.sp.recipes.repository.RecipeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;


import java.io.File;
import java.util.List;
import java.util.Map;


@Component
public class DataLoader implements CommandLineRunner {
private final RecipeRepository repo;
private final ObjectMapper mapper = new ObjectMapper();


public DataLoader(RecipeRepository repo) { this.repo = repo; }


@Override public void run(String... args) throws Exception {
// Load only when table empty
if (repo.count() > 0) return;


File f = new ClassPathResource("recipes.json").getFile();
List<Map<String, Object>> rows = mapper.readValue(f, new TypeReference<>() {});


for (Map<String, Object> r : rows) {
Recipe rec = new Recipe();
rec.setCuisine(str(r.get("cuisine")));
rec.setTitle(str(r.get("title")));
rec.setRating(flo(r.get("rating")));
rec.setPrep_time(intOrNull(r.get("prep_time")));