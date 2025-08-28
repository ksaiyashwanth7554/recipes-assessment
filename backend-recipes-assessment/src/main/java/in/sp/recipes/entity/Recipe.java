package in.sp.recipes.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "recipes")
@Getter @Setter @NoArgsConstructor
public class Recipe {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@Column(length = 255)
private String cuisine;


@Column(length = 255)
private String title;


private Float rating; // NaN -> NULL handled in loader
private Integer prep_time; // NaN -> NULL
private Integer cook_time; // NaN -> NULL
private Integer total_time; // NaN -> NULL


@Column(columnDefinition = "TEXT")
private String description;


@Column(columnDefinition = "jsonb")
private String nutrients; // stored as raw JSON string


@Column(length = 255)
private String serves;


// Derived convenience for filtering by calories (numeric)
private Integer caloriesValue; // extracted from nutrients.calories (e.g. "389 kcal" -> 389)
}