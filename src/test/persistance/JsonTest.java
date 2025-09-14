package persistance;

import model.Recipe;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {

    protected void checkRecipe(Recipe r, Recipe other) {
       assertEquals(r.getName(), other.getName());
       assertEquals(r.getCookingTime(), other.getCookingTime());
       assertEquals(r.getIngredients(), other.getIngredients());
       assertEquals(r.getNotes(), other.getNotes());
       assertEquals(r.getSteps(), other.getSteps());
       assertEquals(r.getTags(), other.getTags());
    }

}
