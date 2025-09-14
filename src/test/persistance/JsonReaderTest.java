package persistance;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import model.Recipe;
import model.RecipeCollection;
import model.RecipeTag;
import persistence.JsonReader;

import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest extends JsonTest{

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            RecipeCollection rc = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmtpyRecipeCollection() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyRecipeCollection.json");
        try {
            RecipeCollection rc = reader.read();
            assertTrue(rc.getRecipes().isEmpty());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralRecipeCollection() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralRecipeCollection.json");
        try {
            RecipeCollection rc = reader.read();
            List<Recipe> recipes = rc.getRecipes();
            Recipe r1 = new Recipe("Chicken sandwich");
            r1.addIngredient("chicken");
            r1.addIngredient("bread");
            r1.addNote("Use chicken thigh");
            r1.addNote("It's better with sambal mayo");
            r1.addStep("Boil chicken in 30 minutes");
            r1.addStep("Cut tomatoes into slices");
            r1.addTag(RecipeTag.SPICY);
            Recipe r2 = new Recipe("Pasta");
            r2.addIngredient("Noodles");
            r2.addIngredient("Meatball");
            r2.addNote("Don't use raw noodles");
            r2.addNote("Don't use fresh meatballs");
            r2.addStep("Boil noodles in 7 minutes");
            r2.addStep("Fry meatballs with lots of oil");
            r2.addTag(RecipeTag.HIGH_CALORIES);
            assertEquals(2, recipes.size());
            checkRecipe(r1, recipes.get(0));
            checkRecipe(r2, recipes.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
