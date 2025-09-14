package persistance;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import model.Recipe;
import model.RecipeCollection;
import model.RecipeTag;
import persistence.JsonReader;
import persistence.JsonWriter;

// Citation: code obtained from JsonSerializationDemo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

public class JsonWriterTest extends JsonTest{

    @Test
    void testWriterInvalidFile() {
        try {
            RecipeCollection rc = new RecipeCollection();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:recipecollection.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyRecipeCollection() {
        try {
            RecipeCollection rc = new RecipeCollection();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyRecipeCollection.json");
            writer.open();
            writer.write(rc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyRecipeCollection.json");
            rc = reader.read();
            assertTrue(rc.getRecipes().isEmpty());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralRecipeCollection() {
        try {
            RecipeCollection rc = new RecipeCollection();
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
            rc.addRecipe(r1);
            rc.addRecipe(r2);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralRecipeCollection.json");
            writer.open();
            writer.write(rc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralRecipeCollection.json");
            rc = reader.read();
            assertEquals(2, rc.getRecipes().size());
            checkRecipe(r1, rc.getRecipes().get(0));
            checkRecipe(r2, rc.getRecipes().get(1));
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
