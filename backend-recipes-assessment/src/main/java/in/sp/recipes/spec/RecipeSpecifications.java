package in.sp.recipes.spec;


import org.springframework.data.jpa.domain.Specification;


public class RecipeSpecifications {
public static Specification<Recipe> titleContains(String q) {
return (root, cq, cb) -> q == null || q.isBlank() ? null : cb.like(cb.lower(root.get("title")), "%" + q.toLowerCase() + "%");
}
public static Specification<Recipe> cuisineEquals(String c) {
return (root, cq, cb) -> c == null || c.isBlank() ? null : cb.equal(cb.lower(root.get("cuisine")), c.toLowerCase());
}
public static Specification<Recipe> ratingOp(String expr) {
returnpackage in.sp.recipes.spec;


import in.sp.recipes.entity.Recipe;
import org.springframework.data.jpa.domain.Specification;


public class RecipeSpecifications {
public static Specification<Recipe> titleContains(String q) {
return (root, cq, cb) -> q == null || q.isBlank() ? null : cb.like(cb.lower(root.get("title")), "%" + q.toLowerCase() + "%");
}
public static Specification<Recipe> cuisineEquals(String c) {
return (root, cq, cb) -> c == null || c.isBlank() ? null : cb.equal(cb.lower(root.get("cuisine")), c.toLowerCase());
}
public static Specification<Recipe> ratingOp(String expr) {
return numericOp(expr, "rating");
}
public static Specification<Recipe> totalTimeOp(String expr) {
return numericOp(expr, "total_time");
}
public static Specification<Recipe> caloriesOp(String expr) {
return numericOp(expr, "caloriesValue");
}


private static Specification<Recipe> numericOp(String expr, String field) {
if (expr == null || expr.isBlank()) return null;
String op = "=";
String num = expr;
if (expr.startsWith(">=") || expr.startsWith("<=")) { op = expr.substring(0,2); num = expr.substring(2); }
else if (expr.startsWith(">") || expr.startsWith("<")) { op = expr.substring(0,1); num = expr.substring(1); }
num = num.trim();
try {
Double val = Double.valueOf(num);
return (root, cq, cb) -> switch (op) {
case ">=" -> cb.greaterThanOrEqualTo(root.get(field), val);
case ">" -> cb.greaterThan(root.get(field), val);
case "<=" -> cb.lessThanOrEqualTo(root.get(field), val);
case "<" -> cb.lessThan(root.get(field), val);
default -> cb.equal(root.get(field), val);
};
} catch (Exception e) { return null; }
}
} numericOp(expr, "rating");
}
public static Specification<Recipe> totalTimeOp(String expr) {
return numericOp(expr, "total_time");
}
public static Specification<Recipe> caloriesOp(String expr) {
return numericOp(expr, "caloriesValue");
}


private static Specification<Recipe> numericOp(String expr, String field) {
if (expr == null || expr.isBlank()) return null;
String op = "=";
String num = expr;
if (expr.startsWith(">=") || expr.startsWith("<=")) { op = expr.substring(0,2); num = expr.substring(2); }
else if (expr.startsWith(">") || expr.startsWith("<")) { op = expr.substring(0,1); num = expr.substring(1); }
num = num.trim();
try {
Double val = Double.valueOf(num);
return (root, cq, cb) -> switch (op) {
case ">=" -> cb.greaterThanOrEqualTo(root.get(field), val);
case ">" -> cb.greaterThan(root.get(field), val);
case "<=" -> cb.lessThanOrEqualTo(root.get(field), val);
case "<" -> cb.lessThan(root.get(field), val);
default -> cb.equal(root.get(field), val);
};
} catch (Exception e) { return null; }
}
}
