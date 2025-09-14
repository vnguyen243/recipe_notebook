package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.json.JSONArray;
import org.json.JSONObject;

// represents a single recipe experiment
public class Recipe {

    private String name;
    private Set<String> ingredients;
    private List<String> steps;
    private int cookingTime;
    private List<String> notes;
    private Set<RecipeTag> tags;
    
    //EFFECTS: Construct a new cooking experiment with given name
    //         with empty ingredients, step, tags, no notes, and cookingTime == 0
    public Recipe(String name) {
        this.name = name;
        ingredients = new HashSet<>();
        steps = new ArrayList<>();
        cookingTime = 0;
        notes = new ArrayList<>();
        tags = new HashSet<>();
    }

    // REQUIRES: ingredients is not an empty string
    // MODIFIES: this
    // EFFECT: if ingredient has not been in the list, adds ingredient to list of ingredients
    //         otherwise do nothing
    public void addIngredient(String ingredient) {
        ingredients.add(ingredient);
    }

    // REQUIRES: step is not an empty string
    // MODIFIES: this
    // EFFECTS: adds a step to the list of steps
    public void addStep(String step) {
        steps.add(step);
    }

    // MODIFIES: this
    // EFFECTS: adds a note to the list of notes
    public void addNote(String note) {
        notes.add(note);
    }

    // MODIFIES: this, EvenLog instance
    // EFFECTS: if the tag has not already been in the list, adds a new RecipeTag to the list of tags
    //          otherwise do nothing
    public void addTag(RecipeTag tag) {
        tags.add(tag);
        EventLog.getInstance().logEvent(new Event("Added tag " + tag + " to " + getName()));
    }

    // REQUIRES: cookingTime > 0
    // MODIFIES: this, EvenLog instance
    // EFFECTS: sets the cooking time
    public void setCookingTime(int cookingTime) {
        if (this.cookingTime != 0) {
            this.cookingTime = cookingTime;
            EventLog.getInstance().logEvent(new Event("Updated cooking time of " + getName() + " to " + cookingTime));
        } else {
            this.cookingTime = cookingTime;
        }
    }

    // REQUIRES: name is not an empty string
    // MODIFIES: this, EvenLog instance
    // EFFECTS: updates name of the recipe
    public void setName(String name) {
        String oldName = this.name;
        this.name = name;
        EventLog.getInstance().logEvent(new Event("Updated recipe's name from " + oldName + " to " + name));
    }

    // MODIFIES: this, EvenLog instance
    // EFFECTS: removes an ingredient if it exists
    public void removeIngredient(String ingredient) {
        if (ingredients.contains(ingredient)) {
            ingredients.remove(ingredient);
            EventLog.getInstance().logEvent(new Event("Removed ingredient " + ingredient + " from " + getName()));
        }
    }

    // MODIFIES: this, EvenLog instance
    // EFFECTS: removes a step if it exists
    public void removeStep(String step) {
        for (int i = 0; i < steps.size(); i++) {
            if (steps.get(i).equals(step)) {
                steps.remove(i);
                EventLog.getInstance().logEvent(new Event("Removed ingredient " + step + " from " + getName()));
                break;
            }
        }
    }

    // MODIFIES: this, EvenLog instance
    // EFFECTS: removes a tag if it exists
    public void removeTag(RecipeTag tag) {
        if (tags.contains(tag)) {
            tags.remove(tag);
            EventLog.getInstance().logEvent(new Event("Removed ingredient " + tag + " from " + getName()));
        }
    }

    // MODIFIES: this, EvenLog instance
    // EFFECTS: removes a note if it exists
    public void removeNote(String note) {
        for (int i = 0; i < notes.size(); i++) {
            if (notes.get(i).equals(note)) {
                notes.remove(i);
                EventLog.getInstance().logEvent(new Event("Removed ingredient " + note + " from " + getName()));
                break;
            }
        }
    }

    // getters
    public String getName() {
        return name;
    }

    public Set<String> getIngredients() {
        return ingredients;
    }

    public List<String> getSteps() {
        return steps;
    }

    public int getCookingTime() {
        return cookingTime;
    }

    public List<String> getNotes() {
        return notes;
    }

    public Set<RecipeTag> getTags() {
        return tags;
    }

    // Citation: all the toJson* methods obtained from JsonSerializationDemo
    // https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

    // EFFECTS: returns recipe as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("ingredients", ingredientsToJson());
        json.put("steps", stepsToJson());
        json.put("cookingTime", cookingTime);
        json.put("notes", notesToJson());
        json.put("tags", tagsToJson());
        return json;
    }

    // EFFECTS: returns ingredients in ingredients list as a JSON array
    private JSONArray ingredientsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (String i : ingredients) {
            jsonArray.put(i);
        }
        return jsonArray;
    }

    // EFFECTS: returns steps in steps list as a JSON array
    private JSONArray stepsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (String s : steps) {
            jsonArray.put(s);
        }
        return jsonArray;
    }

    // EFFECTS: returns notes in notes list as a JSON array
    private JSONArray notesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (String n : notes) {
            jsonArray.put(n);
        }
        return jsonArray;
    }

    // EFFECTS: returns tags in tags list as a JSON array
    private JSONArray tagsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (RecipeTag t : tags) {
            jsonArray.put(t);
        }
        return jsonArray;
    }
}