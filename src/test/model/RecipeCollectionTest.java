package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class RecipeCollectionTest {

    private RecipeCollection testRecipeCollection;
    private Recipe r1;
    private Recipe r2;
    private Recipe r3;

    @BeforeEach
    public void runBefore() {
        testRecipeCollection = new RecipeCollection();
        r1 = new Recipe("Pizza");
        r2 = new Recipe("Sushi");
        r3 = new Recipe("Pho");
    }

    @Test
    public void testConstructor() {
        assertTrue(testRecipeCollection.getRecipes().isEmpty());
    }

    @Test
    public void testAddRecipe() {
        testRecipeCollection.addRecipe(r1);
        assertEquals(1, testRecipeCollection.getRecipes().size());
        assertEquals(r1, testRecipeCollection.getRecipes().get(0));

        testRecipeCollection.addRecipe(r1);
        assertEquals(1, testRecipeCollection.getRecipes().size());
        assertEquals(r1, testRecipeCollection.getRecipes().get(0));

        testRecipeCollection.addRecipe(r2);
        assertEquals(2, testRecipeCollection.getRecipes().size());
        assertEquals(r1, testRecipeCollection.getRecipes().get(0));
        assertEquals(r2, testRecipeCollection.getRecipes().get(1));
    }

    @Test
    public void testRemoveRecipe() {
        testRecipeCollection.removeRecipe(r1);
        assertTrue(testRecipeCollection.getRecipes().isEmpty());

        testRecipeCollection.addRecipe(r1);
        testRecipeCollection.addRecipe(r2);
        testRecipeCollection.removeRecipe(r3);
        assertEquals(2, testRecipeCollection.getRecipes().size());
        assertEquals(r1, testRecipeCollection.getRecipes().get(0));
        assertEquals(r2, testRecipeCollection.getRecipes().get(1));

        testRecipeCollection.removeRecipe(r1);
        assertEquals(1, testRecipeCollection.getRecipes().size());
        assertEquals(r2, testRecipeCollection.getRecipes().get(0));

        testRecipeCollection.removeRecipe(r2);
        assertTrue(testRecipeCollection.getRecipes().isEmpty());
    }

    @Test
    public void testFindRecipeByName() {
        assertNull(testRecipeCollection.findRecipeByName("Pasta"));
        
        testRecipeCollection.addRecipe(r1);
        testRecipeCollection.addRecipe(r2);
        testRecipeCollection.addRecipe(r3);

        assertNull(testRecipeCollection.findRecipeByName("Grilled duck"));
        assertEquals(r1, testRecipeCollection.findRecipeByName("Pizza"));
        assertEquals(r2, testRecipeCollection.findRecipeByName("Sushi"));
        assertEquals(r3, testRecipeCollection.findRecipeByName("Pho"));
    }

    @Test
    public void testFilterRecipeByTag() {
        List<Recipe> list1 = testRecipeCollection.filterRecipeByTag(RecipeTag.HOT);
        assertTrue(list1.isEmpty());

        testRecipeCollection.addRecipe(r1);
        testRecipeCollection.addRecipe(r2);
        testRecipeCollection.addRecipe(r3);

        List<Recipe> list2 = testRecipeCollection.filterRecipeByTag(RecipeTag.SALTY);
        assertTrue(list2.isEmpty());

        r1.addTag(RecipeTag.HIGH_CALORIES);
        r2.addTag(RecipeTag.SPICY);
        r3.addTag(RecipeTag.HIGH_CALORIES);
        List<Recipe> list3 = testRecipeCollection.filterRecipeByTag(RecipeTag.LOW_CALORIES);
        assertTrue(list3.isEmpty());

        List<Recipe> list4 = testRecipeCollection.filterRecipeByTag(RecipeTag.HIGH_CALORIES);
        assertEquals(2, list4.size());
        assertEquals(r1, list4.get(0));
        assertEquals(r3, list4.get(1));

        r1.addTag(RecipeTag.SPICY);
        List<Recipe> list5 = testRecipeCollection.filterRecipeByTag(RecipeTag.SPICY);
        assertEquals(2, list5.size());
        assertEquals(r1, list5.get(0));
        assertEquals(r2, list5.get(1));
    }
}
