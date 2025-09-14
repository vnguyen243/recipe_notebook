package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Recipe;
import model.RecipeCollection;
import model.RecipeTag;

// Represents a reader that reads recipes collection from JSON data stored in file
public class JsonReader {
    private String source;

    // Citation: code obtained from JsonSerializationDemo
    // https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads recipes collection from file and returns it;
    // throws IOException if an error occurs reading data from file
    public RecipeCollection read() throws IOException {
        String jsonData = readFile(source);
        JSONArray jsonArray = new JSONArray(jsonData);
        RecipeCollection rc = parseRecipeCollection(jsonArray);
        rc.logDataLoaded();
        return rc;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();
        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();
    }

    // EFFECTS: parses recipe collection from JSON array and returns it
    private RecipeCollection parseRecipeCollection(JSONArray jsonArray) {
        RecipeCollection rc = new RecipeCollection();
        addRecipes(rc, jsonArray);
        return rc;
    }

    // MODIFIES: rc
    // EFFECTS: parses recipes from JSON array and adds them to recipe collection
    private void addRecipes(RecipeCollection rc, JSONArray jsonArray) {
        for (Object json : jsonArray) {
            JSONObject nextRecipe = (JSONObject) json;
            addRecipe(rc, nextRecipe);
        }
    }

    // MODIFIES: rc
    // EFFECTS: parses recipe from JSON object and adds it to recipe collection
    private void addRecipe(RecipeCollection rc, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Recipe recipe = new Recipe(name);
        int cookingTime = jsonObject.getInt("cookingTime");
        recipe.setCookingTime(cookingTime);
        JSONArray ingredients = jsonObject.getJSONArray("ingredients");
        addIngredients(recipe, ingredients);
        JSONArray steps = jsonObject.getJSONArray("steps");
        addSteps(recipe, steps);
        JSONArray notes = jsonObject.getJSONArray("notes");
        addNotes(recipe, notes);
        JSONArray tags = jsonObject.getJSONArray("tags");
        addTags(recipe, tags);
        rc.addRecipe(recipe);
    }

    // MODIFIES: recipe
    // EFFECTS: parses notes from JSON array and adds them to recipe
    private void addNotes(Recipe recipe, JSONArray jsonArray) {
        for (Object json : jsonArray) {
            String nextNote = json.toString();
            recipe.addNote(nextNote);
        }
    }

    // MODIFIES: recipe
    // EFFECTS: parses ingredients from JSON array and adds them to recipe
    private void addIngredients(Recipe recipe, JSONArray jsonArray) {
        for (Object json : jsonArray) {
            String nextIngredient = json.toString();
            recipe.addIngredient(nextIngredient);
        }
    }

    // MODIFIES: recipe
    // EFFECTS: parses steps from JSON array and adds them to recipe
    private void addSteps(Recipe recipe, JSONArray jsonArray) {
        for (Object json : jsonArray) {
            String nextStep = json.toString();
            recipe.addStep(nextStep);
        }
    }

    // MODIFIES: recipe
    // EFFECTS: parses tags from JSON array and adds them to recipe
    private void addTags(Recipe recipe, JSONArray jsonArray) {
        for (Object json : jsonArray) {
            RecipeTag nextTag = RecipeTag.valueOf(json.toString());
            recipe.addTag(nextTag);
        }
    }
}
