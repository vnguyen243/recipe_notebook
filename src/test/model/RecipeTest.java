package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RecipeTest {

    private Recipe testRecipe;
    
    @BeforeEach
    public void runBefore() {
        testRecipe = new Recipe("Chicken sandwich");
    }

    @Test
    public void testConstructor() {
        assertEquals("Chicken sandwich", testRecipe.getName());
        assertTrue(testRecipe.getIngredients().isEmpty());
        assertTrue(testRecipe.getSteps().isEmpty());
        assertTrue(testRecipe.getNotes().isEmpty());
        assertTrue(testRecipe.getTags().isEmpty());
        assertEquals(0, testRecipe.getCookingTime());
    }

    @Test
    public void testAddIngredient() {
        testRecipe.addIngredient("Bread");
        assertEquals(1, testRecipe.getIngredients().size());
        assertTrue(testRecipe.getIngredients().contains("Bread"));
        testRecipe.addIngredient("Bread");
        assertEquals(1, testRecipe.getIngredients().size());
        assertTrue(testRecipe.getIngredients().contains("Bread"));
        testRecipe.addIngredient("Tomato");
        assertEquals(2, testRecipe.getIngredients().size());
        assertTrue(testRecipe.getIngredients().contains("Tomato"));
    }

    @Test
    public void testAddStep() {
        String step1 = "Sprinkle pepper on one side of each chicken cutlet";
        String step2 = "Heat oil in a large skillet; brown garlic in oil, then add chicken, pepper-side-down";
        testRecipe.addStep(step1);
        assertEquals(1, testRecipe.getSteps().size());
        assertEquals(step1, testRecipe.getSteps().get(0));
        testRecipe.addStep(step2);
        assertEquals(2, testRecipe.getSteps().size());
        assertEquals(step2, testRecipe.getSteps().get(1));
    }

    @Test
    public void testAddNote() {
        String note0 = "";
        String note1 = "White bread tastes better";
        String note2 = "Use chicken thigh";
        testRecipe.addNote(note0);
        assertEquals(1, testRecipe.getNotes().size());
        assertEquals(note0, testRecipe.getNotes().get(0));
        testRecipe.addNote(note1);
        assertEquals(2, testRecipe.getNotes().size());
        assertEquals(note1, testRecipe.getNotes().get(1));
        testRecipe.addNote(note2);
        assertEquals(3, testRecipe.getNotes().size());
        assertEquals(note2, testRecipe.getNotes().get(2));
    }

    @Test
    public void testAddTag() {
        testRecipe.addTag(RecipeTag.SPICY);
        assertEquals(1, testRecipe.getTags().size());
        assertTrue(testRecipe.getTags().contains(RecipeTag.SPICY));
        testRecipe.addTag(RecipeTag.SPICY);
        assertEquals(1, testRecipe.getTags().size());
        assertTrue(testRecipe.getTags().contains(RecipeTag.SPICY));
        testRecipe.addTag(RecipeTag.HOT);
        assertEquals(2, testRecipe.getTags().size());
        assertTrue(testRecipe.getTags().contains(RecipeTag.HOT));
    }

    @Test
    public void testSetCookingTime() {
        testRecipe.setCookingTime(10);
        assertEquals(10, testRecipe.getCookingTime());
        testRecipe.setCookingTime(15);
        assertEquals(15, testRecipe.getCookingTime());
    } 

    @Test
    public void testSetName() {
        testRecipe.setName("Chicken burger");
        assertEquals("Chicken burger", testRecipe.getName());
        testRecipe.setName("Spicy chicken sandwich");
        assertEquals("Spicy chicken sandwich", testRecipe.getName());
    }

    @Test
    public void testRemoveIngredient() {
        testRecipe.addIngredient("Bread");
        testRecipe.addIngredient("Mayonaise");
        testRecipe.removeIngredient("Chicken");
        assertEquals(2, testRecipe.getIngredients().size());
        assertTrue(testRecipe.getIngredients().contains("Bread"));
        assertTrue(testRecipe.getIngredients().contains("Mayonaise"));

        testRecipe.removeIngredient("Mayonaise");
        assertEquals(1, testRecipe.getIngredients().size());
        assertFalse(testRecipe.getIngredients().contains("Mayonaise"));
    }

    @Test
    public void testRemoveStep() {
        String step1 = "Sprinkle pepper on one side of each chicken cutlet";
        String step2 = "Heat oil in a large skillet; brown garlic in oil, then add chicken, pepper-side-down";
        String step3 = "Mix mayonaise with sour cream";
        testRecipe.addStep(step1);
        testRecipe.addStep(step2);
        testRecipe.removeStep(step3);
        assertEquals(2, testRecipe.getSteps().size());
        assertEquals(step1, testRecipe.getSteps().get(0));
        assertEquals(step2, testRecipe.getSteps().get(1));

        testRecipe.removeStep(step1);
        assertEquals(1, testRecipe.getSteps().size());
        assertEquals(step2, testRecipe.getSteps().get(0));
    }

    @Test
    public void testRemoveTag() {
        testRecipe.addTag(RecipeTag.HOT);
        testRecipe.addTag(RecipeTag.SPICY);
        testRecipe.removeTag(RecipeTag.SWEET);
        assertEquals(2, testRecipe.getTags().size());
        assertTrue(testRecipe.getTags().contains(RecipeTag.HOT));
        assertTrue(testRecipe.getTags().contains(RecipeTag.SPICY));

        testRecipe.removeTag(RecipeTag.SPICY);
        assertEquals(1, testRecipe.getTags().size());
        assertFalse(testRecipe.getTags().contains(RecipeTag.SPICY));
    }

    @Test
    public void testRemoveNote() {
        String note1 = "White bread tastes better";
        String note2 = "Use chicken thigh";
        String note3 = "It tastes better with ketchup";
        testRecipe.addNote(note1);
        testRecipe.addNote(note2);
        testRecipe.removeNote(note3);
        assertEquals(2, testRecipe.getNotes().size());
        assertEquals(note1, testRecipe.getNotes().get(0));
        assertEquals(note2, testRecipe.getNotes().get(1));

        testRecipe.removeNote(note1);
        assertEquals(1, testRecipe.getNotes().size());
        assertEquals(note2, testRecipe.getNotes().get(0));
    }
}