package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


 // Console-based application for managing recipe experiments.

public class RecipeApp {
    private static final String JSON_STORE = "./data/recipeCollection.json";
    private RecipeCollection notebook;
    private Scanner scanner;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: constructs and runs the recipe application
    public RecipeApp() {
        notebook = new RecipeCollection();
        scanner = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runApp();
    }

    // MODIFIES: this
    // EFFECTS: handles user input and menu navigation
    private void runApp() {
        boolean running = true;
        while (running) {
            printMenu();
            String command = scanner.nextLine();
            if (1 <= Integer.parseInt(command) && Integer.parseInt(command) <= 5) {
                runApp(command);
            } else if (command.equals("6")) {
                removeRecipe();
            } else if (command.equals("7")) {
                saveRecipeCollection();
            } else if (command.equals("8")) {
                loadRecipeCollection();
            } else if (command.equals("9")) {
                running = false;
            } else {
                System.out.println("Invalid selection. Try again.");
            }
        }
    }

    private void runApp(String command) {
        if (command.equals("1")) {
            addRecipe();
        } else if (command.equals("2")) {
            viewRecipes();
        } else if (command.equals("3")) {
            viewRecipeDetails();
        } else if (command.equals("4")) {
            filterRecipes();
        } else if (command.equals("5")) {
            modifyRecipe();
        }
    }
    

    // EFFECTS: prints the menu options
    private void printMenu() {
        System.out.println("Recipe Notebook");
        System.out.println("1 - Add recipe");
        System.out.println("2 - View all recipes");
        System.out.println("3 - View a recipes");
        System.out.println("4 - Filter recipes by tag");
        System.out.println("5 - Modify a recipe");
        System.out.println("6 - Remove a recipe");
        System.out.println("7 - Save recipe collection to file");
        System.out.println("8 - Load recipe collection from file");
        System.out.println("9 - Exit");
        System.out.print("Enter your choice: ");
    }

    // MODIFIES: this
    // EFFECTS: handles user input to create and add a new recipe
    private void addRecipe() {
        System.out.print("Enter recipe name: ");
        String name = scanner.nextLine();
        Recipe recipe = new Recipe(name);
        System.out.println("Enter ingredients (type 'done' to finish):");
        while (true) {
            String ingredient = scanner.nextLine();
            if (ingredient.equalsIgnoreCase("done")) {
                break;
            }
            recipe.addIngredient(ingredient);
        }
        System.out.println("Enter preparation steps (type 'done' to finish):");
        while (true) {
            String step = scanner.nextLine();
            if (step.equalsIgnoreCase("done")) {
                break;
            }
            recipe.addStep(step);
        }
        addRecipe2(recipe);
    }

    private void addRecipe2(Recipe recipe) {
        System.out.print("Enter cooking time (minutes): ");
        int time = Integer.parseInt(scanner.nextLine());
        recipe.setCookingTime(time);
        System.out.print("Add the tag: ");
        boolean running = true;
        while (running) {
            try {
                String tagName = scanner.nextLine().toUpperCase();
                RecipeTag tag = RecipeTag.valueOf(tagName);
                recipe.addTag(tag);
                running = false;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid tag. Try again");
            }
        }
        notebook.addRecipe(recipe);
        System.out.println("Recipe added successfully!");
    }

    // EFFECTS: displays all saved recipes
    private void viewRecipes() {
        for (Recipe recipe : notebook.getRecipes()) {
            System.out.println(" - " + recipe.getName());
        }
    }

    // EFFECTS: filters recipes by tag
    private void filterRecipes() {
        System.out.println("Enter tag (spicy, sweet, salty, low_calories, high_calories, hot): ");
        String tagName = scanner.nextLine().toUpperCase();
        try {
            RecipeTag tag = RecipeTag.valueOf(tagName);
            for (Recipe recipe : notebook.filterRecipeByTag(tag)) {
                System.out.println(" - " + recipe.getName());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid tag.");
        }
    }

    // EFFECTS: displays details of a specific recipe
    private void viewRecipeDetails() {
        System.out.print("Enter recipe name to view details: ");
        String name = scanner.nextLine();
        Recipe recipe = notebook.findRecipeByName(name);
        if (recipe == null) {
            System.out.println("Recipe not found.");
            return;
        }
        System.out.println("Name: " + recipe.getName());
        System.out.println("Cooking time: " + recipe.getCookingTime() + " minutes");
        System.out.println("Ingredients: " + String.join(", ", recipe.getIngredients()));
        System.out.println("Steps: ");
        int stepNumber = 1;
        for (String step : recipe.getSteps()) {
            System.out.println("  " + stepNumber + ". " + step);
            stepNumber++;
        }
        System.out.println("Notes: ");
        int noteNumber = 1;
        for (String note : recipe.getNotes()) {
            System.out.println("  " + noteNumber + ". " + note);
            noteNumber++;
        }
        System.out.println("Tags: " + recipe.getTags());
    }

    // EFFECTS: handles user input to choose modification for specific recipe
    private void modifyRecipe() {
        System.out.print("Enter recipe name to modify: ");
        String name = scanner.nextLine();
        Recipe recipe = notebook.findRecipeByName(name);
        if (recipe == null) {
            System.out.println("Recipe not found.");
            return;
        }
        System.out.println("Modify " + recipe.getName());
        System.out.println("1 - Remove an ingredient");
        System.out.println("2 - Remove a step");
        System.out.println("3 - Remove a tag");
        System.out.println("4 - Add a tag");
        System.out.println("5 - Update cooking time");
        System.out.println("6 - Update name");
        System.out.println("7 - Remove a note");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        modifySelection(choice, recipe);
    }

    // EFFECT: modify a specific recipe
    private void modifySelection(String choice, Recipe recipe) {
        if (choice.equals("1")) {
            removeIngredient(recipe);
        } else if (choice.equals("2")) {
            removeStep(recipe);
        } else if (choice.equals("3")) {
            removeTag(recipe);
        } else if (choice.equals("4")) {
            addTag(recipe);
        } else if (choice.equals("5")) {
            updateCookingTime(recipe);
        } else if (choice.equals("6")) {
            updateName(recipe);
        } else if (choice.equals("7")) {
            removeNote(recipe);
        } else {
            System.out.println("Invalid option.");
        }
    }

    // helper methods for modifyRecipe method

    // MODIFIES: recipe
    // EFFECTS: handles user input to remove a recipe's ingredient
    private void removeIngredient(Recipe recipe) {
        System.out.println("Ingredients: " + recipe.getIngredients());
        System.out.print("Enter ingredient to remove: ");
        String ingredient = scanner.nextLine();
        if (recipe.getIngredients().contains(ingredient)) {
            recipe.removeIngredient(ingredient);
            System.out.println("Ingredient removed.");
        } else {
            System.out.println("Ingredient not found.");
        }
    }

    // MODIFIES: recipe
    // EFFECTS: handles user input to remove a recipe's step
    private void removeStep(Recipe recipe) {
        System.out.println("Steps: " + recipe.getSteps());
        System.out.print("Enter step to remove: ");
        String step = scanner.nextLine();
        if (recipe.getSteps().contains(step)) {
            recipe.removeStep(step);
            System.out.println("Step removed.");
        } else {
            System.out.println("Step not found.");
        }
    }

    // MODIFIES: recipe
    // EFFECTS: handles user input to remove a recipe's tag
    private void removeTag(Recipe recipe) {
        System.out.println("Tags: " + recipe.getTags());
        System.out.print("Enter tag to remove: ");
        String tagName = scanner.nextLine().toUpperCase();
        try {
            RecipeTag tag = RecipeTag.valueOf(tagName);
            if (recipe.getTags().contains(tag)) {
                recipe.removeTag(tag);
                System.out.println("Tag removed.");
            } else {
                System.out.println("Tag not found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid tag.");
        }
    }
    
    // MODIFIES: recipe
    // EFFECTS: handles user input to add a recipe's tag
    private void addTag(Recipe recipe) {
        System.out.println("Tags: " + recipe.getTags());
        System.out.println("Enter a new tag: ");
        String tagName = scanner.nextLine().toUpperCase();
        try {
            RecipeTag tag = RecipeTag.valueOf(tagName);
            recipe.addTag(tag);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid tag.");
        }
    }
    
    // MODIFIES: recipe
    // EFFECTS: handles user input and sets a new cooking time
    private void updateCookingTime(Recipe recipe) {
        System.out.print("Enter new cooking time (minutes): ");
        try {
            int time = Integer.parseInt(scanner.nextLine());
            if (time > 0) {
                recipe.setCookingTime(time);
                System.out.println("Cooking time updated.");
            } else {
                System.out.println("Invalid time. Must be greater than zero.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }
    
    // MODIFIES: recipe
    // EFFECTS: handles user input and set a new name for the recipe
    private void updateName(Recipe recipe) {
        System.out.print("Enter new a new name: ");
        String name = scanner.nextLine();
        recipe.setName(name);
        System.out.println("Name updated.");
    }

    // MODIFIES: recipe
    // EFFECTS: handles user input to remove a recipe's note
    private void removeNote(Recipe recipe) {
        System.out.println("Notes: " + recipe.getNotes());
        System.out.print("Enter note to remove: ");
        String note = scanner.nextLine();
        if (recipe.getNotes().contains(note)) {
            recipe.removeNote(note);
            System.out.println("Note removed.");
        } else {
            System.out.println("Note not found.");
        }
    }

    // MODIFIES: this
    // EFFECTS: handles user input and removes the specific recipe if it exists
    //          otherwise print out the error message
    private void removeRecipe() {
        System.out.print("Enter the name of the recipe to remove: ");
        String name = scanner.nextLine();
        Recipe result = notebook.findRecipeByName(name);
        if (result != null) {
            notebook.removeRecipe(result);
            System.out.println("Recipe removed successfully.");
        } else {
            System.out.println("Recipe not found.");
        }
    }

    // EFFECTS: saves the recipe collection to file
    private void saveRecipeCollection() {
        try {
            jsonWriter.open();
            jsonWriter.write(notebook);
            jsonWriter.close();
            System.out.println("Saved recipe collection to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads recipe collection from file
    private void loadRecipeCollection() {
        try {
            notebook = jsonReader.read();
            System.out.println("Loaded recipe collection from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
