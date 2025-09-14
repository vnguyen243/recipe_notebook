package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

// GUI-friendly backend for managing recipe experiments
public class RecipeAppCaller {
    private static final String JSON_STORE = "./data/recipeCollection.json";
    private RecipeCollection notebook;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: constructs the backend for recipe application
    public RecipeAppCaller() {
        notebook = new RecipeCollection();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    // MODIFIES: this
    // EFFECTS: adds a new recipe to the collection
    public void addRecipe(String name, List<String> ingredients, List<String> steps, 
            List<String> notes, int cookingTime, List<RecipeTag> tags) {
        Recipe recipe = new Recipe(name);
        ingredients.forEach(recipe::addIngredient);
        steps.forEach(recipe::addStep);
        notes.forEach(recipe::addNote);
        recipe.setCookingTime(cookingTime);
        tags.forEach(recipe::addTag);
        notebook.addRecipe(recipe);
    }

    // EFFECTS: returns a list of all recipe names
    public List<Recipe> getAllRecipes() {
        return notebook.getRecipes();
    }

    // EFFECTS: finds and returns a recipe by name, or null if not found
    public Recipe getRecipeByName(String name) {
        return notebook.findRecipeByName(name);
    }
    
    // MODIFIES: this
    // EFFECTS: removes a recipe by name
    public boolean removeRecipe(String name) {
        Recipe recipe = notebook.findRecipeByName(name);
        if (recipe != null) {
            notebook.removeRecipe(recipe);
            return true;
        }
        return false;
    }

    // EFFECTS: filters recipes by a given tag
    public List<Recipe> filterRecipesByTag(RecipeTag tag) {
        return notebook.filterRecipeByTag(tag);
    }

    // EFFECTS: saves the recipe collection to file
    public String saveRecipeCollection() {
        try {
            jsonWriter.open();
            jsonWriter.write(notebook);
            jsonWriter.close();
            return "Recipes saved successfully!";
        } catch (FileNotFoundException e) {
            return "Error: Unable to write to file.";
        }
    }

    // MODIFIES: this
    // EFFECTS: loads recipe collection from file
    public String loadRecipeCollection() {
        try {
            notebook = jsonReader.read();
            return "Recipes loaded successfully!";
        } catch (IOException e) {
            return "Error: Unable to read from file.";
        }
    }
}
