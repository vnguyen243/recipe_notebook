package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import model.Event;
import model.EventLog;
import model.Recipe;
import model.RecipeTag;

// RecipeAppGUI is the graphical user interface for managing a recipe notebook.
// It provides buttons for adding, viewing, modifying, filtering, and saving recipes.


public class RecipeAppGUI {
    private RecipeAppCaller backend;
    private JFrame frame;

    // MODIFIES: this
    // EFFECTS: Initializes and displays the GUI with action listeners for user interactions.
    public RecipeAppGUI() {
        setUp();

        JButton addRecipeButton = new JButton("Add Recipe");
        JButton viewRecipesButton = new JButton("View All Recipes");
        JButton viewRecipeByNameButton = new JButton("View Recipe by Name");
        JButton filterRecipesButton = new JButton("Filter Recipes by Tag");
        JButton modifyRecipeButton = new JButton("Modify Recipe");
        JButton removeRecipeButton = new JButton("Remove Recipe");
        JButton saveButton = new JButton("Save Recipes");
        JButton loadButton = new JButton("Load Recipes");

        addButton(addRecipeButton, viewRecipesButton, viewRecipeByNameButton, filterRecipesButton, 
                modifyRecipeButton, removeRecipeButton, saveButton, loadButton);

        addRecipeButton.addActionListener(e -> openAddRecipeWindow());
        viewRecipesButton.addActionListener(e -> openRecipeListWindow());
        viewRecipeByNameButton.addActionListener(e -> openViewRecipeByNameWindow());
        filterRecipesButton.addActionListener(e -> openFilterByTagWindow());
        modifyRecipeButton.addActionListener(e -> openModifyRecipeWindow());
        removeRecipeButton.addActionListener(e -> openRemoveRecipeWindow());
        saveButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, backend.saveRecipeCollection()));
        loadButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, backend.loadRecipeCollection()));

        frame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: sets up frame and backend
    private void setUp() {
        backend = new RecipeAppCaller();
        frame = new JFrame("Recipe Notebook");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new GridLayout(4, 2));
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printLogEvents();
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: adds buttons to frame
    private void addButton(JButton addRec, JButton viewRec, JButton viewARect, JButton filterRec,
            JButton modifyRec, JButton removeRec, JButton saveRec, JButton loadRec) {
        frame.add(addRec);
        frame.add(viewRec);
        frame.add(viewARect);
        frame.add(filterRec);
        frame.add(modifyRec);
        frame.add(removeRec);
        frame.add(saveRec);
        frame.add(loadRec);
    }

    // MODIFIES: this
    // EFFECTS: Displays a dialog to collect recipe details and adds the recipe to the collection.
    private void openAddRecipeWindow() {
        JTextField nameField = new JTextField();
        JTextArea ingredientsArea = new JTextArea(5, 20);
        JTextArea stepsArea = new JTextArea(5, 20);
        JTextArea notesArea = new JTextArea(5, 20);
        JTextField cookingTimeField = new JTextField();
        JComboBox<RecipeTag> tagComboBox = new JComboBox<>(RecipeTag.values());

        JPanel panel = new JPanel(new GridLayout(6, 2));
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Ingredients (one per line):"));
        panel.add(new JScrollPane(ingredientsArea));
        panel.add(new JLabel("Steps (one per line):"));
        panel.add(new JScrollPane(stepsArea));
        panel.add(new JLabel("Notes (one per line):"));
        panel.add(new JScrollPane(notesArea));
        panel.add(new JLabel("Cooking Time (minutes):"));
        panel.add(cookingTimeField);
        panel.add(new JLabel("Tag:"));
        panel.add(tagComboBox);
        openAddRecipeWindow2(panel, nameField, ingredientsArea, stepsArea, notesArea, cookingTimeField, tagComboBox);
    }

    // MODIFIES: this
    // EFFECTS: Displays a dialog to collect recipe details and adds the recipe to the collection
    private void openAddRecipeWindow2(JPanel panel, JTextField nameField, JTextArea ingredientsArea, 
            JTextArea stepsArea, JTextArea notesArea, 
            JTextField cookingTimeField, JComboBox<RecipeTag> tagComboBox) {
        int result = JOptionPane.showConfirmDialog(frame, panel, "Add Recipe", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            List<String> ingredients = List.of(ingredientsArea.getText().split("\n"));
            List<String> steps = List.of(stepsArea.getText().split("\n"));
            List<String> notes = List.of(notesArea.getText().split("\n"));
            int cookingTime = Integer.parseInt(cookingTimeField.getText());
            RecipeTag tag = (RecipeTag) tagComboBox.getSelectedItem();

            List<RecipeTag> tags = new ArrayList<>();
            tags.add(tag);
            backend.addRecipe(name, ingredients, steps, notes, cookingTime, tags);
            JOptionPane.showMessageDialog(frame, "Recipe added successfully!");
        }
    }

    // EFFECTS: Displays a dialog of a list of recipes
    private void openRecipeListWindow() {
        JFrame recipeListFrame = new JFrame("All Recipes");
        recipeListFrame.setSize(400, 300);
        recipeListFrame.setLayout(new BorderLayout());

        DefaultListModel<String> listModel = new DefaultListModel<>();
        List<Recipe> recipes = backend.getAllRecipes();
        for (Recipe recipe : recipes) {
            listModel.addElement(recipe.getName());
        }

        JList<String> recipeJList = new JList<>(listModel);
        recipeListFrame.add(new JScrollPane(recipeJList), BorderLayout.CENTER);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> recipeListFrame.dispose());
        recipeListFrame.add(backButton, BorderLayout.SOUTH);

        recipeListFrame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: Displays a dialog to pick recipe details remove the recipe from the collection if it exists
    private void openRemoveRecipeWindow() {
        String name = JOptionPane.showInputDialog("Enter Recipe Name to Remove:");
        boolean removed = backend.removeRecipe(name);
        if (removed) {
            JOptionPane.showMessageDialog(frame, "Recipe removed successfully.");
        } else {
            JOptionPane.showMessageDialog(frame, "Recipe not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: Displays a dialog to show recipes filtered by tags
    private void openFilterByTagWindow() {
        JFrame filterFrame = new JFrame("Filter Recipes by Tag");
        filterFrame.setSize(500, 400);
        filterFrame.setLayout(new GridLayout(2, 3));
        
        for (RecipeTag tag : RecipeTag.values()) {
            JButton tagButton = new JButton(tag.name());
            tagButton.addActionListener(new FilterTagListener(tag, backend));
            filterFrame.add(tagButton);
        }
        
        filterFrame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: Displays a dialog to choose recipe to modify and modifies it.
    private void openModifyRecipeWindow() {
        String name = JOptionPane.showInputDialog("Enter Recipe Name to Modify:");
        Recipe recipe = backend.getRecipeByName(name);
        if (recipe != null) {
            String[] options = {"Remove Ingredient", "Remove Step", "Remove Note", 
                    "Remove Tag", "Add Tag", "Update Cooking Time", "Update Name"};
            int choice = JOptionPane.showOptionDialog(frame, "Select an action:", "Modify Recipe",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
            modifyDetails(choice, recipe);
            JOptionPane.showMessageDialog(frame, "Recipe updated successfully!");
        } else {
            JOptionPane.showMessageDialog(frame, "Recipe not found!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: hanles modification for a specific recipe based on user's choice
    private void modifyDetails(int choice, Recipe recipe) {
        if (choice == 0) {
            recipe.removeIngredient(JOptionPane.showInputDialog("Enter ingredient to remove:"));
        } else if (choice == 1) {
            recipe.removeStep(JOptionPane.showInputDialog("Enter step to remove:"));
        } else if (choice == 2) {
            recipe.removeNote(JOptionPane.showInputDialog("Enter note to remove:"));
        } else if (choice == 3) {
            recipe.removeTag((RecipeTag) JOptionPane.showInputDialog(frame, "Select tag to remove:", 
                    "Remove Tag", JOptionPane.QUESTION_MESSAGE, null, RecipeTag.values(), RecipeTag.values()[0]));
        } else if (choice == 4) {
            recipe.addTag((RecipeTag) JOptionPane.showInputDialog(frame, "Select tag to add:", 
                    "Add Tag", JOptionPane.QUESTION_MESSAGE, null, RecipeTag.values(), RecipeTag.values()[0]));
        } else if (choice == 5) {
            recipe.setCookingTime(Integer.parseInt(JOptionPane.showInputDialog("Enter new cooking time:")));
        } else {
            recipe.setName(JOptionPane.showInputDialog("Enter new recipe name:"));
        }
    }

    // MODIFIES: this
    // EFFECTS: Displays a dialog to choose a recipe and displays its details if it exists in the collection
    private void openViewRecipeByNameWindow() {
        String name = JOptionPane.showInputDialog("Enter Recipe Name:");
        Recipe recipe = backend.getRecipeByName(name);
        if (recipe != null) {
            StringBuilder details = new StringBuilder();
            details.append("Name: ").append(recipe.getName()).append("\n");
            details.append("Cooking Time: ").append(recipe.getCookingTime()).append(" minutes\n");
            details.append("Ingredients:\n");
            displaysDetails(details, recipe.getIngredients());
            details.append("Steps:\n");
            displaysDetails(details, recipe.getSteps());
            details.append("Notes:\n");
            displaysDetails(details, recipe.getNotes());
            details.append("Tags: ").append(recipe.getTags()).append("\n");
            JTextArea textArea = new JTextArea(details.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            JOptionPane.showMessageDialog(frame, scrollPane, "Recipe Details", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(frame, "Recipe not found!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // EFFECTS: displays details of lists of ingrdients, steps, notes
    private void displaysDetails(StringBuilder details, Collection<String> list) {
        for (String s : list) {
            details.append(" - ").append(s).append("\n");
        }
    }

    // EFFECTS: print log events in the console
    private void printLogEvents() {
        EventLog log = EventLog.getInstance();
        for (Event event : log) {
            System.out.println(event.toString());
        }
    }

}