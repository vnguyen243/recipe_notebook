package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;

// represents the list recipes
public class RecipeCollection {

    private List<Recipe> recipes;

    // EFFECTS: constructs a recipe collect with no recipe
    public RecipeCollection() {
        recipes = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds a new recipe to the notebook if it's not duplicated
    //          otherwise do nothing
    public void addRecipe(Recipe recipe) {
        if (!recipes.contains(recipe)) {
            recipes.add(recipe);
            EventLog.getInstance().logEvent(new Event("Added " + recipe.getName() + " recipe!"));
        }
    }

    // MODIFIES: this
    // EFFECTS: remove recipe if it exists
    //          otherwise do nothing
    public void removeRecipe(Recipe recipe) {
        if (recipes.contains(recipe)) {
            recipes.remove(recipe);
            EventLog.getInstance().logEvent(new Event("Removed " + recipe.getName() + " recipe!"));
        }
    }

    // EFFECTS: finds recipe in list of recipes by the given name
    //          return null if no recipe found
    public Recipe findRecipeByName(String name) {
        for (int i = 0; i < recipes.size(); i++) {
            if (recipes.get(i).getName().equals(name)) {
                return recipes.get(i);
            }
        }
        return null;
    }

    // EFFECTS: returns list of recipes matching the given tag
    //          returns empty list if no recipe found
    public List<Recipe> filterRecipeByTag(RecipeTag tag) {
        List<Recipe> listWithTag = new ArrayList<>();
        for (Recipe r : recipes) {
            if (r.getTags().contains(tag)) {
                listWithTag.add(r);
            }
        }
        return listWithTag;
    }

    // EFFECTS: returns list of all recipes
    public List<Recipe> getRecipes() {
        return recipes;
    }

    // Citation: all the toJson* methods obtained from JsonSerializationDemo
    // https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

    // EFFECTS: returns list of recipes as a JSON array
    public JSONArray toJson() {
        JSONArray jsonArray = new JSONArray();
        for (Recipe r : recipes) {
            jsonArray.put(r.toJson());
        }
        EventLog.getInstance().logEvent(new Event("Saved recipe collection!"));
        return jsonArray;
    }

    // MODIFIES: EventLog instance
    // EFFECTS: Logs an event indicating that recipe data has been successfully loaded
    public void logDataLoaded() {
        EventLog.getInstance().logEvent(new Event("Loaded recipe collection"));
    }
}
